package defpackage;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* renamed from: Ku2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1125Ku2 implements InterfaceC0917Iu2 {
    public final InterfaceC0917Iu2 N;
    public final Range O;
    public final Range P;
    public final HashSet Q;

    public C1125Ku2(InterfaceC0917Iu2 interfaceC0917Iu2, Size size) {
        HashSet hashSet = new HashSet();
        this.Q = hashSet;
        this.N = interfaceC0917Iu2;
        int a = interfaceC0917Iu2.a();
        this.O = Range.create(Integer.valueOf(a), Integer.valueOf(((int) Math.ceil(4096.0d / a)) * a));
        int g = interfaceC0917Iu2.g();
        this.P = Range.create(Integer.valueOf(g), Integer.valueOf(((int) Math.ceil(2160.0d / g)) * g));
        if (size != null) {
            hashSet.add(size);
        }
        List list = S61.a;
        hashSet.addAll(S61.a.contains(Build.MODEL.toLowerCase(Locale.US)) ? Collections.singleton(new Size(1920, 1080)) : Collections.emptySet());
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final int a() {
        return this.N.a();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range b() {
        return this.N.b();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range d(int i) {
        Integer valueOf = Integer.valueOf(i);
        Range range = this.P;
        boolean contains = range.contains((Range) valueOf);
        InterfaceC0917Iu2 interfaceC0917Iu2 = this.N;
        AbstractC9082zT2.d("Not supported height: " + i + " which is not in " + range + " or can not be divided by alignment " + interfaceC0917Iu2.g(), contains && i % interfaceC0917Iu2.g() == 0);
        return this.O;
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range e(int i) {
        Integer valueOf = Integer.valueOf(i);
        Range range = this.O;
        boolean contains = range.contains((Range) valueOf);
        InterfaceC0917Iu2 interfaceC0917Iu2 = this.N;
        AbstractC9082zT2.d("Not supported width: " + i + " which is not in " + range + " or can not be divided by alignment " + interfaceC0917Iu2.a(), contains && i % interfaceC0917Iu2.a() == 0);
        return this.P;
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final int g() {
        return this.N.g();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range i() {
        return this.O;
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final boolean j(int i, int i2) {
        HashSet hashSet = this.Q;
        if (!hashSet.isEmpty() && hashSet.contains(new Size(i, i2))) {
            return true;
        }
        if (this.O.contains((Range) Integer.valueOf(i))) {
            if (this.P.contains((Range) Integer.valueOf(i2))) {
                InterfaceC0917Iu2 interfaceC0917Iu2 = this.N;
                if (i % interfaceC0917Iu2.a() == 0 && i2 % interfaceC0917Iu2.g() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range o() {
        return this.P;
    }
}
