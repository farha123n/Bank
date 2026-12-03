
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionStorage {

    public static void saveTransactions(List<Transaction> transactions,String path) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(path, true))) {


            for (Transaction transaction : transactions) {

                String line = ""
                        + transaction.getType() + ","
                        + transaction.getAmount() + ","
                        + transaction.getTimestamp();

                writer.write(line);
                writer.newLine();
            }
        }
        catch (IOException e){
            System.out.println("there is an io exception");
        }
    }

    public static List<Transaction> loadTransactions(String path) {

        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = reader.readLine()) != null) {



                String[] data = line.split(",");

                TransactionType transactionType =
                        TransactionType.valueOf(data[0]);

                double amount = Double.parseDouble(data[1]);

                LocalDateTime timestamp =
                        LocalDateTime.parse(data[2]);

                Transaction transaction =
                        new Transaction(transactionType, amount);

                transactions.add(transaction);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return transactions;
    }



}




