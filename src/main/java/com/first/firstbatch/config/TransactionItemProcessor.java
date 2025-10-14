package com.first.firstbatch.config;

import com.first.firstbatch.model.Transaction;
import com.first.firstbatch.model.Type;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

import java.text.SimpleDateFormat;

public class TransactionItemProcessor  implements ItemProcessor<String, Transaction> {

    private Logger logger = LoggerFactory.getLogger(TransactionItemProcessor.class);
    @Override
    public Transaction process(String item) throws Exception {
        String[] split = item.split(",");
        Transaction transaction = new Transaction();
        transaction.setAccountId(Long.parseLong(split[1]));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy-HH:mm");
        transaction.setDate(sdf.parse(split[2]));
        Type type = Type.valueOf(split[3]);
      transaction.setAmount(Double.parseDouble(split[4]));
      transaction.setType(type);
      logger.info("Transaction item processed: " +split+"---------->" + transaction);
      return transaction;
    }
}
