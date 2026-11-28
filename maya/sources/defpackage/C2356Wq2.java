package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Wq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2356Wq2 implements InterfaceC5420kp1 {
    public final W7 a;
    public final String b;
    public final byte[] c;
    public final ArrayList d;
    public final LinkedHashMap e;
    public volatile boolean f;
    public final ConcurrentHashMap.KeySetView g;
    public final String h;

    public C2356Wq2(byte[] bArr, W7 w7, String str, Map map, List list) {
        this.a = w7;
        this.b = str;
        this.c = Arrays.copyOf(bArr, bArr.length);
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            arrayList.add(Arrays.copyOf(bArr2, bArr2.length));
        }
        this.d = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(CP0.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            byte[] bArr3 = (byte[]) entry.getValue();
            linkedHashMap.put(key, Arrays.copyOf(bArr3, bArr3.length));
        }
        this.e = linkedHashMap;
        this.g = ConcurrentHashMap.newKeySet();
        byte[] bArr4 = AbstractC5012jC0.a;
        byte[] bArr5 = this.c;
        this.h = bArr5.length == 32 ? AbstractC6140ni.y(AbstractC5012jC0.a(bArr5, AbstractC5012jC0.a, AbstractC5012jC0.c, 4), "", null, null, C0619Fy0.X, 30) : "";
    }

    @Override // defpackage.InterfaceC5420kp1
    public final EnumC5169jp1 a(String str) {
        return b(str) != null ? EnumC5169jp1.N : EnumC5169jp1.O;
    }

    @Override // defpackage.InterfaceC5420kp1
    public final byte[] b(String str) {
        byte[] bArr;
        if (this.f || (bArr = (byte[]) this.e.get(str)) == null) {
            return null;
        }
        if (!(!this.g.contains(str))) {
            bArr = null;
        }
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final void c(List list) {
        for (Map.Entry entry : this.e.entrySet()) {
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (!list.contains(str)) {
                this.g.add(str);
                AbstractC6140ni.o(bArr);
            }
        }
    }

    public final List d() {
        if (this.f) {
            return H30.N;
        }
        Set keySet = this.e.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (!this.g.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return SK.j0(arrayList);
    }

    public final List e() {
        if (this.f) {
            return H30.N;
        }
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            arrayList2.add(Arrays.copyOf(bArr, bArr.length));
        }
        return arrayList2;
    }

    public final void f() {
        this.f = true;
        AbstractC6140ni.o(this.c);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            AbstractC6140ni.o((byte[]) it.next());
        }
        Iterator it2 = this.e.values().iterator();
        while (it2.hasNext()) {
            AbstractC6140ni.o((byte[]) it2.next());
        }
    }

    public final String toString() {
        return "UnlockGrant(kid=" + this.h + ", " + this.a + ", tier=" + this.b + ", packs=" + this.e.size() + ")";
    }
}
