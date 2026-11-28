package com.google.crypto.tink.mac;

import com.google.errorprone.annotations.Immutable;

@Immutable
/* loaded from: classes2.dex */
public interface ChunkedMac {
    ChunkedMacComputation createComputation();

    ChunkedMacVerification createVerification(byte[] bArr);
}
