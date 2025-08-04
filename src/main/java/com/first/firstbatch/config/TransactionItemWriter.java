package com.first.firstbatch.config;

import com.first.firstbatch.model.Transaction;
import com.first.firstbatch.repository.TransactionRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
@Data


public class TransactionItemWriter implements ItemWriter<Transaction> {

    private final TransactionRepository transactionRepository;

    public TransactionItemWriter(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }


    @Override
    public void write(Chunk<? extends Transaction> chunk) throws Exception {
        chunk.forEach(item -> {
          transactionRepository.save(item);
            System.out.println("Transaction saved : "+item);
        });
    }
}
