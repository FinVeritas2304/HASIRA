import java.io.*;
import java.math.BigInteger;
import java.nio.file.*;
import java.util.*;
import org.json.*;

public class PolynomialConstant {
    public static void main(String[] args) throws Exception {
        // Read JSON file (give filename in args[0])
        if (args.length == 0) {
            System.out.println("Usage: java PolynomialConstant <input.json>");
            return;
        }

        String jsonData = new String(Files.readAllBytes(Paths.get(args[0])));
        JSONObject obj = new JSONObject(jsonData);

        JSONObject keys = obj.getJSONObject("keys");
        int n = keys.getInt("n");
        int k = keys.getInt("k");

        List<BigInteger> roots = new ArrayList<>();
        for (String key : obj.keySet()) {
            if (key.equals("keys")) continue;
            JSONObject rootObj = obj.getJSONObject(key);
            int base = Integer.parseInt(rootObj.getString("base"));
            String value = rootObj.getString("value");
            BigInteger root = new BigInteger(value, base);
            roots.add(root);
        }

        // pick first k roots
        BigInteger product = BigInteger.ONE;
        for (int i = 0; i < k; i++) {
            product = product.multiply(roots.get(i));
        }

        // constant term
        int degree = k - 1;
        BigInteger constant = (degree % 2 == 0) ? product : product.negate();

        System.out.println("Constant term (c) = " + constant);
    }
}
