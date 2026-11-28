package defpackage;

import java.util.NoSuchElementException;

/* renamed from: lO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5563lO2 extends AbstractC4789iI2 {
    public final C8562xO2 O;
    public AbstractC4789iI2 P;

    public C5563lO2(CO2 co2) {
        super(2);
        this.O = new C8562xO2(co2);
        this.P = b();
    }

    @Override // defpackage.AbstractC4789iI2
    public final byte a() {
        AbstractC4789iI2 abstractC4789iI2 = this.P;
        if (abstractC4789iI2 == null) {
            throw new NoSuchElementException();
        }
        byte a = abstractC4789iI2.a();
        if (!this.P.hasNext()) {
            this.P = b();
        }
        return a;
    }

    public final C8550xL2 b() {
        C8562xO2 c8562xO2 = this.O;
        if (c8562xO2.hasNext()) {
            return new C8550xL2(c8562xO2.next());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P != null;
    }
}
