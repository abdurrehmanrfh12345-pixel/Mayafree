package defpackage;

import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.json.JSONArray;

/* renamed from: yB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8760yB2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Serializable R;
    public LinkedHashSet S;
    public LinkedHashSet T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8760yB2(String str, CS cs) {
        super(2, cs);
        this.W = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8760yB2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8760yB2 c8760yB2 = new C8760yB2(this.W, cs);
        c8760yB2.V = obj;
        return c8760yB2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        String encode;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        LinkedHashSet linkedHashSet3;
        LinkedHashSet linkedHashSet4;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            encode = URLEncoder.encode(this.W, "UTF-8");
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet = new LinkedHashSet();
            AB2 ab2 = AB2.a;
            String s = AbstractC5894mj.s("https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=", encode);
            this.V = interfaceC7329sT;
            this.R = encode;
            this.S = linkedHashSet5;
            this.T = linkedHashSet;
            this.U = 1;
            Object d = ab2.d(s, this);
            if (d == enumC7579tT) {
                return enumC7579tT;
            }
            linkedHashSet2 = linkedHashSet5;
            obj = d;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                linkedHashSet3 = this.S;
                linkedHashSet4 = (LinkedHashSet) this.R;
                LX2.c(obj);
                str = (String) obj;
                if (str != null) {
                    try {
                        JSONArray optJSONArray = new JSONArray(str).optJSONArray(1);
                        if (optJSONArray == null) {
                            optJSONArray = new JSONArray();
                        }
                        int length = optJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            linkedHashSet4.add(optJSONArray.optString(i2));
                        }
                        if (optJSONArray.length() > 0) {
                            linkedHashSet3.add("DuckDuckGo");
                        }
                    } catch (Throwable unused) {
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedHashSet4) {
                    if (!AbstractC2396Xa2.p((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                return new C1727Qp1(arrayList, linkedHashSet3);
            }
            linkedHashSet = this.T;
            linkedHashSet2 = this.S;
            encode = (String) this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            LX2.c(obj);
        }
        String str2 = (String) obj;
        if (str2 != null) {
            try {
                JSONArray optJSONArray2 = new JSONArray(str2).optJSONArray(1);
                if (optJSONArray2 == null) {
                    optJSONArray2 = new JSONArray();
                }
                int length2 = optJSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    linkedHashSet2.add(optJSONArray2.optString(i3));
                }
                if (optJSONArray2.length() > 0) {
                    linkedHashSet.add("Google");
                }
            } catch (Throwable unused2) {
            }
        }
        AB2 ab22 = AB2.a;
        String g = AbstractC1815Rl1.g("https://duckduckgo.com/ac/?q=", encode, "&type=list");
        this.V = interfaceC7329sT;
        this.R = linkedHashSet2;
        this.S = linkedHashSet;
        this.T = null;
        this.U = 2;
        obj = ab22.d(g, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        linkedHashSet3 = linkedHashSet;
        linkedHashSet4 = linkedHashSet2;
        str = (String) obj;
        if (str != null) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r1.hasNext()) {
        }
        return new C1727Qp1(arrayList2, linkedHashSet3);
    }
}
