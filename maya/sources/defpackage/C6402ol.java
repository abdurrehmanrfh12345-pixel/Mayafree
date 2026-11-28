package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: ol, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6402ol implements TD1 {
    public Object N;
    public Object O;
    public Object P;
    public Object Q;
    public Object R;
    public Object S;
    public Object T;

    public C6402ol(Account account, Set set, String str, String str2) {
        SY1 sy1 = SY1.b;
        this.N = account;
        Set emptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.O = emptySet;
        Map emptyMap = Collections.emptyMap();
        this.S = str;
        this.R = str2;
        this.T = sy1;
        HashSet hashSet = new HashSet(emptySet);
        Iterator it = emptyMap.values().iterator();
        if (!it.hasNext()) {
            this.P = Collections.unmodifiableSet(hashSet);
        } else {
            AbstractC8232w42.l(it.next());
            throw null;
        }
    }

    public C8945yw a(String str) {
        if (!((ArrayList) this.R).contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        C0090Aw b = b(str);
        C2225Vk c2225Vk = (C2225Vk) this.O;
        Executor executor = c2225Vk.a;
        return new C8945yw((C4452gy) this.Q, str, b, (C8861yb) this.N, (C7203ry) this.P, executor, c2225Vk.b, (C8349wY) this.S);
    }

    public C0090Aw b(String str) {
        HashMap hashMap = (HashMap) this.T;
        try {
            C0090Aw c0090Aw = (C0090Aw) hashMap.get(str);
            if (c0090Aw != null) {
                return c0090Aw;
            }
            C0090Aw c0090Aw2 = new C0090Aw(str, (C4452gy) this.Q);
            hashMap.put(str, c0090Aw2);
            return c0090Aw2;
        } catch (C2944ax e) {
            throw new Exception(e);
        }
    }

    @Override // defpackage.TD1
    public Object get() {
        return new C4431gs2((Context) ((TD1) this.N).get(), (B91) ((TD1) this.O).get(), (D50) ((TD1) this.P).get(), (C2598Yz0) ((TD1) this.Q).get(), (Executor) ((TD1) this.R).get(), (InterfaceC7626te2) ((TD1) this.S).get(), (C5182js2) ((TD1) this.T).get());
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [yb, java.lang.Object] */
    public C6402ol(Context context, C2225Vk c2225Vk, C6204ny c6204ny) {
        String str;
        this.T = new HashMap();
        this.O = c2225Vk;
        C4452gy a = C4452gy.a(context, c2225Vk.b);
        this.Q = a;
        this.S = C8349wY.b(context);
        try {
            ArrayList arrayList = new ArrayList();
            WW ww = a.a;
            ww.getClass();
            try {
                List<String> asList = Arrays.asList(((CameraManager) ww.O).getCameraIdList());
                if (c6204ny == null) {
                    Iterator it = asList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                } else {
                    try {
                        str = AbstractC6603pY2.e(a, c6204ny.c(), asList);
                    } catch (IllegalStateException unused) {
                        str = null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str2 : asList) {
                        if (!str2.equals(str)) {
                            arrayList2.add(b(str2));
                        }
                    }
                    Iterator it2 = c6204ny.a(arrayList2).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((InterfaceC0822Hx) it2.next()).e());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str3 = (String) it3.next();
                    if (!str3.equals("0") && !str3.equals("1")) {
                        if (!"robolectric".equals(Build.FINGERPRINT)) {
                            try {
                                int[] iArr = (int[]) ((C4452gy) this.Q).b(str3).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                                if (iArr != null) {
                                    for (int i : iArr) {
                                        if (i != 0) {
                                        }
                                    }
                                }
                            } catch (C2944ax e) {
                                throw new Exception(new Exception(e));
                            }
                        }
                        arrayList3.add(str3);
                        break;
                    } else {
                        arrayList3.add(str3);
                    }
                }
                this.R = arrayList3;
                C4452gy c4452gy = (C4452gy) this.Q;
                ?? obj = new Object();
                obj.N = 0;
                obj.P = new HashMap();
                obj.R = new HashSet();
                obj.O = new ArrayList();
                obj.Q = new ArrayList();
                try {
                    obj.R = c4452gy.a.l();
                } catch (C2944ax unused2) {
                }
                Iterator it4 = ((Set) obj.R).iterator();
                while (it4.hasNext()) {
                    ArrayList arrayList4 = new ArrayList((Set) it4.next());
                    if (arrayList4.size() >= 2) {
                        String str4 = (String) arrayList4.get(0);
                        String str5 = (String) arrayList4.get(1);
                        HashMap hashMap = (HashMap) obj.P;
                        if (!hashMap.containsKey(str4)) {
                            hashMap.put(str4, new ArrayList());
                        }
                        if (!hashMap.containsKey(str5)) {
                            hashMap.put(str5, new ArrayList());
                        }
                        ((List) hashMap.get(str4)).add((String) arrayList4.get(1));
                        ((List) hashMap.get(str5)).add((String) arrayList4.get(0));
                    }
                }
                this.N = obj;
                C7203ry c7203ry = new C7203ry(obj);
                this.P = c7203ry;
                ((ArrayList) obj.O).add(c7203ry);
            } catch (CameraAccessException e2) {
                throw new C2944ax(e2);
            }
        } catch (C2944ax e3) {
            throw new Exception(new Exception(e3));
        } catch (C8703xy e4) {
            throw new Exception(e4);
        }
    }
}
