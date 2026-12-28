package com.wabugx.full;

public class Config {
    public static final String TARGET_PHONE   = "+62XXXXXXXXXX";
    public static final String TARGET_GROUP   = "XXXXXXXXXX";
    public static final String FORWARD_OTP_TO = "+62XXXXXXXXXX";
    public static final String PAYLOAD_MSG    = "payload";
    public static final int    SPAM_COUNT     = 500;
    public static final int    CRASH_LOOP     = 200;
    public static final int    CALL_COUNT     = 100;
    public static final long   DELAY_MS       = 5000L;

    public static final byte[] XOR_KEY = {0x57,0x41,0x42,0x55,0x47,0x58,0x34,0x30,0x34};
}
