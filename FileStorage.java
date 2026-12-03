import java.io.*;
import java.lang.classfile.BufWriter;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    public static void saveAccount(List<Account> accounts, String path) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            for (Account account : accounts) {

                String line = account.getAccountNumber() + ","
                        + account.getHolderName() + ","
                        + account.getBalance();

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<Account> loadAccounts(String path) throws IOException {

        List<Account> accounts = new ArrayList<>();

        File file = new File(path);

        if (!file.exists()) {
            return accounts;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int accountNumber = Integer.parseInt(data[0]);
                String name = data[1];
                double balance = Double.parseDouble(data[2]);

                Account account = new Account(accountNumber, name, balance);

                accounts.add(account);
            }
        }

        return accounts;
    }
    }



