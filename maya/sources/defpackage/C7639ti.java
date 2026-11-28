package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;

/* renamed from: ti, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7639ti implements Comparator {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Serializable c;

    public C7639ti(F10 f10, HashMap hashMap) {
        this.b = f10;
        this.c = hashMap;
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public RectF b(Rational rational) {
        float floatValue = rational.floatValue();
        Rational rational2 = (Rational) this.c;
        return floatValue == rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator()) : rational.floatValue() > rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Rational rational = (Rational) obj;
                Rational rational2 = (Rational) obj2;
                boolean z = false;
                if (rational.equals(rational2)) {
                    return 0;
                }
                RectF b = b(rational);
                RectF b2 = b(rational2);
                RectF rectF = (RectF) this.b;
                boolean z2 = b.width() >= rectF.width() && b.height() >= rectF.height();
                if (b2.width() >= rectF.width() && b2.height() >= rectF.height()) {
                    z = true;
                }
                if (z2 && z) {
                    return (int) Math.signum((b.height() * b.width()) - (b2.height() * b2.width()));
                }
                if (z2) {
                    return -1;
                }
                if (z) {
                    return 1;
                }
                return -((int) Math.signum(a(b, rectF) - a(b2, rectF)));
            default:
                int compare = ((Comparator) this.b).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                HashMap hashMap = (HashMap) this.c;
                return AbstractC6467p03.b(Long.valueOf(((EI0) hashMap.get((String) obj2)).c), Long.valueOf(((EI0) hashMap.get((String) obj)).c));
        }
    }

    public C7639ti(Rational rational, Rational rational2) {
        this.c = rational2 == null ? new Rational(4, 3) : rational2;
        this.b = b(rational);
    }
}
