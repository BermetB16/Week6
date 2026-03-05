package interface1.exercise10;

public class AES implements Encryptable{
    private int shift = 3;

    @Override
    public String encrypt(String data) {
        System.out.println("\nAES Encrypting: " + data);
        StringBuilder result = new StringBuilder();
        for (char d : data.toCharArray()) {
            result.append((char)(d + shift));
        }
        String encrypted = result.toString();
        System.out.println("Encrypted: " + encrypted);
        return encrypted;
    }

    @Override
    public String decrypt(String encryptedData) {
        System.out.println("\nAES Decrypting: " + encryptedData);
        StringBuilder result = new StringBuilder();
        for (char c : encryptedData.toCharArray()) {
            result.append((char)(c - shift));
        }
        String decrypted = result.toString();
        System.out.println("Decrypted: " + decrypted);
        return decrypted;
    }
}
