package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.JsonParser;
import defpackage.AA0;
import defpackage.BA0;
import defpackage.C7254sA0;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class JsonUtil {
    private JsonUtil() {
    }

    public static boolean isValidString(String str) {
        return JsonParser.isValidString(str);
    }

    public static AA0 parseJson(String str) {
        try {
            return JsonParser.parse(str).h();
        } catch (BA0 | IOException | IllegalStateException e) {
            throw new JwtInvalidException("invalid JSON: " + e);
        }
    }

    public static C7254sA0 parseJsonArray(String str) {
        try {
            return JsonParser.parse(str).g();
        } catch (BA0 | IOException | IllegalStateException e) {
            throw new JwtInvalidException("invalid JSON: " + e);
        }
    }
}
