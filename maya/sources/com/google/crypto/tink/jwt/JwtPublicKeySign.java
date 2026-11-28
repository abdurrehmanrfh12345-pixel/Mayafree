package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;

@Immutable
/* loaded from: classes2.dex */
public interface JwtPublicKeySign {
    String signAndEncode(RawJwt rawJwt);
}
