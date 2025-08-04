package com.first.firstbatch.config;

import com.first.firstbatch.model.Transaction;
import com.first.firstbatch.repository.TransactionRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;

import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;


@Configuration
@EnableBatchProcessing
public class springBatchConfig {
    @Autowired
    private TransactionRepository transactionRepository ;
    @Bean
    public FlatFileItemReader<String> reader() {
        return new FlatFileItemReaderBuilder<String>()
                .name("transactionItemReader")
                .resource(new ClassPathResource("data.csv"))
                .linesToSkip(1)
                .lineMapper(((line, lineNumber) -> line))
                .build();
    }

    @Bean
    public TransactionItemProcessor processor() {
        return new TransactionItemProcessor();
    }

    @Bean
    public TransactionItemWriter writer() {
        return new TransactionItemWriter(transactionRepository);
    }


    @Bean
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("transactionStep", jobRepository)
                .<String, Transaction>chunk(1, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }


    @Bean
    public Job job(JobRepository jobRepository, Step step) {
        return new JobBuilder("transactionJob", jobRepository)
                .start(step)
                .build();
    }


}
