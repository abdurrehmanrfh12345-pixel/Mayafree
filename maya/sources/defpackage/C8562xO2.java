package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: xO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8562xO2 implements Iterator {
    public final ArrayDeque N;
    public HL2 O;

    public C8562xO2(JL2 jl2) {
        if (!(jl2 instanceof CO2)) {
            this.N = null;
            this.O = (HL2) jl2;
            return;
        }
        CO2 co2 = (CO2) jl2;
        ArrayDeque arrayDeque = new ArrayDeque(co2.T);
        this.N = arrayDeque;
        arrayDeque.push(co2);
        JL2 jl22 = co2.Q;
        while (jl22 instanceof CO2) {
            CO2 co22 = (CO2) jl22;
            this.N.push(co22);
            jl22 = co22.Q;
        }
        this.O = (HL2) jl22;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final HL2 next() {
        HL2 hl2;
        HL2 hl22 = this.O;
        if (hl22 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.N;
            hl2 = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            JL2 jl2 = ((CO2) arrayDeque.pop()).R;
            while (jl2 instanceof CO2) {
                CO2 co2 = (CO2) jl2;
                arrayDeque.push(co2);
                jl2 = co2.Q;
            }
            hl2 = (HL2) jl2;
        } while (hl2.g() == 0);
        this.O = hl2;
        return hl22;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
