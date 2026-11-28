package defpackage;

import java.util.TreeMap;
import org.json.JSONObject;

/* renamed from: aD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2760aD {
    public final InterfaceC0543Ff0 a;
    public final InterfaceC0543Ff0 b;
    public boolean f;
    public C1727Qp1 g;
    public int m;
    public final TreeMap c = new TreeMap();
    public final StringBuilder d = new StringBuilder();
    public String e = "";
    public String h = "";
    public String i = "";
    public int j = -1;
    public int k = -1;
    public int l = -1;

    public C2760aD(A1 a1, P2 p2) {
        this.a = a1;
        this.b = p2;
    }

    public static String a(String str, JSONObject jSONObject) {
        return jSONObject.isNull(str) ? "" : jSONObject.optString(str);
    }
}
