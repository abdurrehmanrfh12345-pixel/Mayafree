package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class PL {
    public final Object a;
    public final InterfaceC1138Ky b;
    public final InterfaceC0543Ff0 c;
    public final Object d;
    public final Throwable e;

    public PL(Object obj, InterfaceC1138Ky interfaceC1138Ky, InterfaceC0543Ff0 interfaceC0543Ff0, Object obj2, Throwable th) {
        this.a = obj;
        this.b = interfaceC1138Ky;
        this.c = interfaceC0543Ff0;
        this.d = obj2;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static PL a(PL pl, InterfaceC1138Ky interfaceC1138Ky, CancellationException cancellationException, int i) {
        Object obj = pl.a;
        if ((i & 2) != 0) {
            interfaceC1138Ky = pl.b;
        }
        InterfaceC1138Ky interfaceC1138Ky2 = interfaceC1138Ky;
        InterfaceC0543Ff0 interfaceC0543Ff0 = pl.c;
        Object obj2 = pl.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = pl.e;
        }
        pl.getClass();
        return new PL(obj, interfaceC1138Ky2, interfaceC0543Ff0, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PL)) {
            return false;
        }
        PL pl = (PL) obj;
        return TX2.b(this.a, pl.a) && TX2.b(this.b, pl.b) && TX2.b(this.c, pl.c) && TX2.b(this.d, pl.d) && TX2.b(this.e, pl.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC1138Ky interfaceC1138Ky = this.b;
        int hashCode2 = (hashCode + (interfaceC1138Ky == null ? 0 : interfaceC1138Ky.hashCode())) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.c;
        int hashCode3 = (hashCode2 + (interfaceC0543Ff0 == null ? 0 : interfaceC0543Ff0.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ PL(Object obj, InterfaceC1138Ky interfaceC1138Ky, InterfaceC0543Ff0 interfaceC0543Ff0, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : interfaceC1138Ky, (i & 4) != 0 ? null : interfaceC0543Ff0, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
