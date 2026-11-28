package defpackage;

import java.util.Enumeration;
import java.util.HashMap;

/* renamed from: a60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2733a60 implements Enumeration {
    public final /* synthetic */ int a;
    public int b;

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        switch (this.a) {
            case 0:
                int i = this.b;
                C5489l60[] c5489l60Arr = C3485d60.c;
                return i < 4;
            default:
                int i2 = this.b;
                C5489l60[] c5489l60Arr2 = C3485d60.c;
                return i2 < 4;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.a) {
            case 0:
                HashMap hashMap = new HashMap();
                for (C5489l60 c5489l60 : C3485d60.d[this.b]) {
                    hashMap.put(c5489l60.b, c5489l60);
                }
                this.b++;
                return hashMap;
            default:
                this.b++;
                return new HashMap();
        }
    }
}
