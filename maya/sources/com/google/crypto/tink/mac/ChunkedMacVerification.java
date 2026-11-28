package com.google.crypto.tink.mac;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public interface ChunkedMacVerification {
    void update(ByteBuffer byteBuffer);

    void verifyMac();
}
