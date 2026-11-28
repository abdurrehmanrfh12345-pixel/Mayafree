package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayDeque;
import org.tensorflow.lite.Interpreter;

/* renamed from: li, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5640li {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public C5640li(Interpreter interpreter, int i) {
        this.b = interpreter;
        this.a = i;
        this.c = new float[][]{new float[i]};
        this.d = new float[][]{new float[1]};
    }

    public Object a() {
        Object removeLast;
        synchronized (this.c) {
            removeLast = ((ArrayDeque) this.b).removeLast();
        }
        return removeLast;
    }

    public void b(Object obj) {
        Object a;
        synchronized (this.c) {
            try {
                a = ((ArrayDeque) this.b).size() >= this.a ? a() : null;
                ((ArrayDeque) this.b).addFirst(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((C1961Sw) this.d) == null || a == null) {
            return;
        }
        ((InterfaceC7188ru0) a).close();
    }

    public boolean c() {
        boolean isEmpty;
        synchronized (this.c) {
            isEmpty = ((ArrayDeque) this.b).isEmpty();
        }
        return isEmpty;
    }

    public C5640li(int i, C1961Sw c1961Sw) {
        this.c = new Object();
        this.a = i;
        this.b = new ArrayDeque(i);
        this.d = c1961Sw;
    }

    public C5640li(float f, float f2, int i) {
        this.a = i;
        this.b = new int[i];
        this.c = new int[i];
        this.d = new float[i + 1];
        if (1 <= i && i < 65) {
            double d = 16000 / 512;
            double d2 = f;
            double d3 = 21.4d;
            double log10 = Math.log10((d2 * 0.00437d) + 1.0d) * 21.4d;
            double log102 = Math.log10((f2 * 0.00437d) + 1.0d) * 21.4d;
            int d4 = AbstractC4078fT0.d(d2 / d);
            d4 = d4 < 1 ? 1 : d4;
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    ((float[]) this.d)[i2] = (float) ((Math.pow(10.0d, ((((log102 - log10) * i2) / this.a) + log10) / d3) - 1.0d) / 0.00437d);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                    d3 = 21.4d;
                }
            }
            int i3 = this.a;
            int i4 = 0;
            while (i4 < i3) {
                ((int[]) this.b)[i4] = d4;
                int i5 = i4 + 1;
                int d5 = AbstractC4078fT0.d(((float[]) this.d)[i5] / d);
                d5 = d5 <= d4 ? d4 + 1 : d5;
                d4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                if (d5 <= 256) {
                    d4 = d5;
                }
                ((int[]) this.c)[i4] = d4;
                i4 = i5;
            }
            return;
        }
        throw new IllegalArgumentException("bands must be 1..64".toString());
    }

    public /* synthetic */ C5640li(int i, Integer num, Integer num2, int i2) {
        this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (String) null);
    }

    public C5640li(int i, Integer num, Integer num2, String str) {
        this.a = i;
        this.b = num;
        this.c = num2;
        this.d = str;
    }
}
