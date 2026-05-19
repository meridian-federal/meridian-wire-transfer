package com.meridian.wire;

import java.util.Map;

public class WireCryptoConfig {
    private static final Map<String, String> ALG = Map.of(
        "outbound-signature", "SHA384withRSA",
        "payload-encryption", "RSA/ECB/OAEPWithSHA-256AndMGF1Padding",
        "inbound-verification", "SHA384withRSA",
        "audit-fingerprint", "SHA-256"
    );

    public String algorithmFor(String purpose) {
        String a = ALG.get(purpose);
        if (a == null) throw new IllegalArgumentException("unknown purpose: " + purpose);
        return a;
    }
}
