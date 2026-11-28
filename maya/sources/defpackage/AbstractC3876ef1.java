package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: ef1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3876ef1 {
    public static final /* synthetic */ int V = 0;
    public final String N;
    public C4378gf1 O;
    public CharSequence P;
    public final ArrayList Q;
    public final C8494x72 R;
    public final LinkedHashMap S;
    public int T;
    public String U;

    static {
        new LinkedHashMap();
    }

    public AbstractC3876ef1(AbstractC0024Af1 abstractC0024Af1) {
        LinkedHashMap linkedHashMap = C0128Bf1.b;
        this.N = AbstractC5297kK2.b(abstractC0024Af1.getClass());
        this.Q = new ArrayList();
        this.R = new C8494x72(0);
        this.S = new LinkedHashMap();
    }

    public final void d(C3375cf1 c3375cf1) {
        ArrayList i = QJ2.i(this.S, new C2893ak0(c3375cf1, 24));
        if (i.isEmpty()) {
            this.Q.add(c3375cf1);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + c3375cf1.a + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + i).toString());
    }

    public final Bundle e(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.S;
        if (bundle == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC8232w42.l(entry.getValue());
            throw null;
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                AbstractC8232w42.l(entry2.getValue());
                throw null;
            }
        }
        return bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        int size;
        LinkedHashMap linkedHashMap;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AbstractC3876ef1)) {
            return false;
        }
        AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) obj;
        boolean b = TX2.b(this.Q, abstractC3876ef1.Q);
        C8494x72 c8494x72 = this.R;
        int g = c8494x72.g();
        C8494x72 c8494x722 = abstractC3876ef1.R;
        if (g == c8494x722.g()) {
            Iterator it = ((C8817yQ) XT1.d(new C8744y72(c8494x72))).iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (!TX2.b(c8494x72.d(intValue), c8494x722.d(intValue))) {
                }
            }
            z = true;
            LinkedHashMap linkedHashMap2 = this.S;
            size = linkedHashMap2.size();
            linkedHashMap = abstractC3876ef1.S;
            if (size == linkedHashMap.size()) {
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    if (linkedHashMap.containsKey(entry.getKey()) && TX2.b(linkedHashMap.get(entry.getKey()), entry.getValue())) {
                    }
                }
                z2 = true;
                return this.T != abstractC3876ef1.T && TX2.b(this.U, abstractC3876ef1.U) && b && z && z2;
            }
            z2 = false;
            if (this.T != abstractC3876ef1.T) {
            }
        }
        z = false;
        LinkedHashMap linkedHashMap22 = this.S;
        size = linkedHashMap22.size();
        linkedHashMap = abstractC3876ef1.S;
        if (size == linkedHashMap.size()) {
        }
        z2 = false;
        if (this.T != abstractC3876ef1.T) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
    
        if ((!defpackage.QJ2.i(r1, new defpackage.C3125bf1(0, r11)).isEmpty()) != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0172 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3626df1 f(C4526hF2 c4526hF2) {
        Bundle bundle;
        int i;
        C3626df1 c3626df1;
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        C3626df1 c3626df12 = null;
        while (it.hasNext()) {
            C3375cf1 c3375cf1 = (C3375cf1) it.next();
            LinkedHashMap linkedHashMap = this.S;
            Uri uri = (Uri) c4526hF2.O;
            if (uri != null) {
                Pattern pattern = (Pattern) c3375cf1.d.getValue();
                Matcher matcher = pattern != null ? pattern.matcher(uri.toString()) : null;
                if (matcher != null && matcher.matches()) {
                    bundle = new Bundle();
                    if (c3375cf1.b(matcher, bundle, linkedHashMap) && (!((Boolean) c3375cf1.e.getValue()).booleanValue() || c3375cf1.c(uri, bundle, linkedHashMap))) {
                        String fragment = uri.getFragment();
                        Pattern pattern2 = (Pattern) c3375cf1.k.getValue();
                        Matcher matcher2 = pattern2 != null ? pattern2.matcher(String.valueOf(fragment)) : null;
                        if (matcher2 != null && matcher2.matches()) {
                            List list = (List) c3375cf1.i.getValue();
                            ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                            int i2 = 0;
                            for (Object obj : list) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                String str = (String) obj;
                                String decode = Uri.decode(matcher2.group(i3));
                                AbstractC8232w42.l(linkedHashMap.get(str));
                                try {
                                    bundle.putString(str, decode);
                                    arrayList2.add(C0589Fq2.a);
                                    i2 = i3;
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                        }
                    }
                }
            }
            bundle = null;
            if (uri != null) {
                String str2 = c3375cf1.a;
                if (str2 != null) {
                    List<String> pathSegments = uri.getPathSegments();
                    List<String> pathSegments2 = Uri.parse(str2).getPathSegments();
                    Set s0 = SK.s0(pathSegments);
                    if (!(pathSegments2 instanceof Collection)) {
                        pathSegments2 = SK.q0(pathSegments2);
                    }
                    s0.retainAll(pathSegments2);
                    i = s0.size();
                    String str3 = (String) c4526hF2.P;
                    boolean z = str3 == null && str3.equals(null);
                    if (bundle == null) {
                        if (z) {
                            Bundle bundle2 = new Bundle();
                            if (uri != null) {
                                Pattern pattern3 = (Pattern) c3375cf1.d.getValue();
                                Matcher matcher3 = pattern3 != null ? pattern3.matcher(uri.toString()) : null;
                                if (matcher3 != null && matcher3.matches()) {
                                    c3375cf1.b(matcher3, bundle2, linkedHashMap);
                                    if (((Boolean) c3375cf1.e.getValue()).booleanValue()) {
                                        c3375cf1.c(uri, bundle2, linkedHashMap);
                                    }
                                }
                            }
                            if (QJ2.i(linkedHashMap, new C3125bf1(1, bundle2)).isEmpty()) {
                            }
                        }
                    }
                    c3626df1 = new C3626df1(this, bundle, c3375cf1.l, i, z);
                    if (c3626df12 != null || c3626df1.compareTo(c3626df12) > 0) {
                        c3626df12 = c3626df1;
                    }
                }
            } else {
                c3375cf1.getClass();
            }
            i = 0;
            String str32 = (String) c4526hF2.P;
            if (str32 == null) {
            }
            if (bundle == null) {
            }
            c3626df1 = new C3626df1(this, bundle, c3375cf1.l, i, z);
            if (c3626df12 != null) {
            }
            c3626df12 = c3626df1;
        }
        return c3626df12;
    }

    public final C3626df1 h(String str) {
        Object obj = null;
        C4526hF2 c4526hF2 = new C4526hF2(Uri.parse(UJ2.b(str)), obj, obj, 28);
        return this instanceof C4378gf1 ? ((C4378gf1) this).l(c4526hF2) : f(c4526hF2);
    }

    public int hashCode() {
        int i = this.T * 31;
        String str = this.U;
        int hashCode = i + (str != null ? str.hashCode() : 0);
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            int i2 = hashCode * 31;
            String str2 = ((C3375cf1) it.next()).a;
            hashCode = (i2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        }
        C8494x72 c8494x72 = this.R;
        if (c8494x72.g() > 0) {
            AbstractC8232w42.l(c8494x72.h(0));
            throw null;
        }
        LinkedHashMap linkedHashMap = this.S;
        for (String str3 : linkedHashMap.keySet()) {
            int i3 = AbstractC2628Zg2.i(hashCode * 31, str3, 31);
            Object obj = linkedHashMap.get(str3);
            hashCode = i3 + (obj != null ? obj.hashCode() : 0);
        }
        return hashCode;
    }

    public final void i(String str) {
        Object obj;
        if (str == null) {
            this.T = 0;
        } else {
            if (!(!AbstractC2396Xa2.p(str))) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            String b = UJ2.b(str);
            this.T = b.hashCode();
            d(new C3375cf1(b));
        }
        ArrayList arrayList = this.Q;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (TX2.b(((C3375cf1) obj).a, UJ2.b(this.U))) {
                    break;
                }
            }
        }
        AbstractC1416Np2.e(arrayList).remove(obj);
        this.U = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append("0x");
        sb.append(Integer.toHexString(this.T));
        sb.append(")");
        String str = this.U;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            sb.append(" route=");
            sb.append(this.U);
        }
        if (this.P != null) {
            sb.append(" label=");
            sb.append(this.P);
        }
        return sb.toString();
    }
}
