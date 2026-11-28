package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.ServiceConfigurationError;

/* renamed from: oT, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6330oT {
    public static final List a;

    static {
        try {
            a = XT1.m(XT1.d(Arrays.asList(new C2289Wa()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
