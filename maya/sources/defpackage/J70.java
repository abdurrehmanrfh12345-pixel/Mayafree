package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class J70 {
    public static final int j = I70.Q.d() - 1;
    public long c;
    public int e;
    public int g;
    public float h;
    public boolean i;
    public I70 a = I70.N;
    public final ArrayList b = new ArrayList();
    public long d = -4611686018427387904L;
    public float f = Float.NaN;

    public J70(long j2) {
        this.c = j2;
    }

    public final G70 a(ArrayList arrayList, int i, int i2, long j2) {
        int i3;
        if (this.a == I70.O) {
            return new E70(8);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((A70) next).a >= 0.9f) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            i3 = 1;
        } else if (arrayList2.size() > 1) {
            i3 = 2;
        } else {
            A70 a70 = (A70) arrayList2.get(0);
            float min = Math.min(i, i2);
            float f = a70.d;
            if (f < 0.22f * min) {
                i3 = 3;
            } else if (f > min * 0.9f) {
                i3 = 4;
            } else {
                float f2 = (f / 2.0f) + a70.b;
                float f3 = (a70.e / 2.0f) + a70.c;
                float f4 = i;
                if (f2 >= f4 * 0.2f && f2 <= f4 * 0.8f) {
                    float f5 = i2;
                    if (f3 >= 0.15f * f5 && f3 <= f5 * 0.85f) {
                        i3 = 0;
                    }
                }
                i3 = 5;
            }
        }
        float f6 = 0.0f;
        if (i3 != 0) {
            this.g = 0;
            this.i = false;
            this.h = 0.0f;
            return new E70(i3);
        }
        this.i = true;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            A70 a702 = (A70) it2.next();
            if (a702.a >= 0.9f) {
                if (j2 - this.d < 700) {
                    return new E70(8);
                }
                H70 b = AbstractC8816yP2.b(a702);
                int ordinal = this.a.ordinal();
                float f7 = b.a;
                if (ordinal == 0) {
                    if (Math.abs(f7) >= 0.12f) {
                        f6 = BU2.k(0.12f / Math.abs(f7), 0.0f, 0.99f);
                    }
                    f6 = 1.0f;
                } else if (ordinal == 1) {
                    f6 = BU2.k(Math.abs(f7) / 0.2f, 0.0f, 1.0f);
                } else if (ordinal != 2) {
                    float f8 = b.b;
                    if (ordinal == 3) {
                        if (!Float.isNaN(this.f)) {
                            f6 = BU2.k((this.f - f8) / 0.07f, 0.0f, 1.0f);
                        }
                        f6 = 1.0f;
                    } else if (ordinal == 4) {
                        if (!Float.isNaN(this.f)) {
                            f6 = BU2.k((f8 - this.f) / 0.07f, 0.0f, 1.0f);
                        }
                        f6 = 1.0f;
                    } else if (ordinal != 5) {
                        throw new RuntimeException();
                    }
                } else {
                    f6 = BU2.k(((-this.e) * f7) / 0.2f, 0.0f, 1.0f);
                }
                this.h = f6;
                boolean z = j2 - this.c >= 7000;
                boolean z2 = f6 >= 1.0f;
                int i4 = (z2 || z) ? this.g + 1 : 0;
                this.g = i4;
                if (i4 < 2) {
                    return new E70((z2 || z) ? 7 : 6);
                }
                this.g = 0;
                return new F70(a702, b);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void b(float[] fArr, H70 h70, long j2) {
        if (this.a == I70.O) {
            return;
        }
        this.b.add(fArr);
        int ordinal = this.a.ordinal();
        if (ordinal == 0) {
            this.f = h70.b;
        } else if (ordinal == 1) {
            this.e = h70.a >= 0.0f ? 1 : -1;
        }
        this.a = (I70) I70.Q.get(this.a.ordinal() + 1);
        this.c = j2;
        this.d = j2;
        this.h = 0.0f;
    }
}
