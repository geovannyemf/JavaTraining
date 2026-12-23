package com.app.codechallenges.interviews.fis.question13;

import java.io.*;

class Amount implements Serializable {
    protected transient String status = "ACTIVE";

    public Amount() {
        status = "ACCOUNT_CREATED";
    }
}

class PremiumAccount extends Amount implements Serializable {
    public PremiumAccount() {
        status = "PREMIUM_CREATED";
    }
}

public class Q13_Serialization {

    public static PremiumAccount serializeAndDeserialize() throws IOException, ClassNotFoundException {
        PremiumAccount account = new PremiumAccount();

        // serialize to bytes
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(account);
        oos.close();

        // deserialize from bytes
        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        return (PremiumAccount) ois.readObject();
    }
}
