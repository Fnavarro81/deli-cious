package com.pluralsight.data;

import com.pluralsight.model.Order;
import com.pluralsight.model.OrderItem;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final String RECEIPTS_DIRECTORY = "receipts";
    private static final DateTimeFormatter FILE_NAME_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String saveReceipt(Order order) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(FILE_NAME_FORMAT) + ".tst";
        File receiptFile = new File(RECEIPTS_DIRECTORY, fileName);

        BigDecimal total = order.getTotal().setScale(2, RoundingMode.HALF_UP);

        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(receiptFile));
        bufferedWriter.write("========================================");
        bufferedWriter.write("               DELI-cious               ");
        bufferedWriter.write("Date: " + now.format(DISPLAY_TIME_FORMAT));
        bufferedWriter.write("========================================");

        for (OrderItem item : order.getItems()) {
            bufferedWriter.write(item.formatReceiptLine());
            bufferedWriter.newLine();
        }

        bufferedWriter.write("=========================================");
        bufferedWriter.write(String.format("%-32s $%6s", "TOTAL", total.toPlainString()));
        bufferedWriter.write("=========================================");

        bufferedWriter.close();

        return receiptFile.getPath();
    }
}
