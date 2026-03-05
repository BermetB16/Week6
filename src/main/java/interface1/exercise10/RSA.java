package interface1.exercise10;

public class RSA implements Encryptable{
    private int multiplier = 5;
    @Override
    public String encrypt(String data) {
        System.out.println("\nRSA Encrypting: " + data);
        StringBuilder result = new StringBuilder();
        for (char c : data.toCharArray()) {
            result.append((char)(c * multiplier));
        }
        String encrypted = result.toString();
        System.out.println("Encrypted: " + encrypted);
        return encrypted;
    }

    @Override
    public String decrypt(String encryptedData) {
        System.out.println("RSA Decrypting: " + encryptedData);
        StringBuilder result = new StringBuilder();
        for (char c : encryptedData.toCharArray()) {
            result.append((char)(c / multiplier));
        }
        String decrypted = result.toString();
        System.out.println("Decrypted: " + decrypted);
        return decrypted;
    }
}
