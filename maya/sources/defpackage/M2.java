package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class M2 extends YQ2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C3297cM b;
    public final /* synthetic */ String c;
    public final /* synthetic */ H2 d;

    public /* synthetic */ M2(C3297cM c3297cM, String str, H2 h2, int i) {
        this.a = i;
        this.b = c3297cM;
        this.c = str;
        this.d = h2;
    }

    @Override // defpackage.YQ2
    public final void b(Object obj) {
        switch (this.a) {
            case 0:
                C3297cM c3297cM = this.b;
                LinkedHashMap linkedHashMap = c3297cM.b;
                String str = this.c;
                Object obj2 = linkedHashMap.get(str);
                H2 h2 = this.d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + h2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue = ((Number) obj2).intValue();
                ArrayList arrayList = c3297cM.d;
                arrayList.add(str);
                try {
                    c3297cM.b(intValue, h2, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                C3297cM c3297cM2 = this.b;
                LinkedHashMap linkedHashMap2 = c3297cM2.b;
                String str2 = this.c;
                Object obj3 = linkedHashMap2.get(str2);
                H2 h22 = this.d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + h22 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = c3297cM2.d;
                arrayList2.add(str2);
                try {
                    c3297cM2.b(intValue2, h22, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str2);
                    throw e2;
                }
        }
    }

    @Override // defpackage.YQ2
    public final void e() {
        switch (this.a) {
            case 0:
                this.b.d(this.c);
                return;
            default:
                this.b.d(this.c);
                return;
        }
    }
}
