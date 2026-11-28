package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Zv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2688Zv2 {
    public static final List a;
    public static final ArrayList b;
    public static final ArrayList c;

    static {
        List m = TK.m(new C3702dy2("Aoede", "Breezy", true), new C3702dy2("Kore", "Firm", true), new C3702dy2("Leda", "Youthful", true), new C3702dy2("Zephyr", "Bright", true), new C3702dy2("Laomedeia", "Upbeat", true), new C3702dy2("Despina", "Smooth", true), new C3702dy2("Erinome", "Clear", true), new C3702dy2("Callirrhoe", "Easy-going", true), new C3702dy2("Autonoe", "Bright", true), new C3702dy2("Gacrux", "Mature", true), new C3702dy2("Pulcherrima", "Forward", true), new C3702dy2("Sulafat", "Warm", true), new C3702dy2("Vindemiatrix", "Gentle", true), new C3702dy2("Algenib", "Gravelly", false), new C3702dy2("Charon", "Informative", false), new C3702dy2("Fenrir", "Excitable", false), new C3702dy2("Puck", "Upbeat", false), new C3702dy2("Orus", "Firm", false), new C3702dy2("Enceladus", "Breathy", false), new C3702dy2("Iapetus", "Clear", false), new C3702dy2("Umbriel", "Easy-going", false), new C3702dy2("Algieba", "Smooth", false), new C3702dy2("Rasalgethi", "Informative", false), new C3702dy2("Alnilam", "Firm", false), new C3702dy2("Schedar", "Even", false), new C3702dy2("Achird", "Friendly", false), new C3702dy2("Zubenelgenubi", "Casual", false), new C3702dy2("Sadachbia", "Lively", false), new C3702dy2("Sadaltager", "Knowledgeable", false), new C3702dy2("Achernar", "Soft", false));
        a = m;
        ArrayList arrayList = new ArrayList();
        for (Object obj : m) {
            if (((C3702dy2) obj).c) {
                arrayList.add(obj);
            }
        }
        b = arrayList;
        List list = a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!((C3702dy2) obj2).c) {
                arrayList2.add(obj2);
            }
        }
        c = arrayList2;
    }

    public static C3702dy2 a(String str) {
        Object obj;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C3702dy2) obj).a, str)) {
                break;
            }
        }
        return (C3702dy2) obj;
    }

    public static String b(EnumC0392Dt1 enumC0392Dt1, String str) {
        return AbstractC5894mj.n(new StringBuilder("voices/"), enumC0392Dt1.N, "_", str, ".ogg");
    }
}
