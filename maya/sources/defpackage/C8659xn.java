package defpackage;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;

/* renamed from: xn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8659xn extends AbstractC0089Av2 {
    public final String b = "SaveableStateHolder_BackStackEntryKey";
    public final UUID c;
    public WeakReference d;

    public C8659xn(C5308kN1 c5308kN1) {
        Object obj;
        LinkedHashMap linkedHashMap = c5308kN1.a;
        try {
            obj = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            AbstractC8232w42.l(c5308kN1.c.remove("SaveableStateHolder_BackStackEntryKey"));
            c5308kN1.d.remove("SaveableStateHolder_BackStackEntryKey");
            obj = null;
        }
        UUID uuid = (UUID) obj;
        if (uuid == null) {
            uuid = UUID.randomUUID();
            c5308kN1.b(uuid, this.b);
        }
        this.c = uuid;
    }

    @Override // defpackage.AbstractC0089Av2
    public final void c() {
        WeakReference weakReference = this.d;
        if (weakReference == null) {
            weakReference = null;
        }
        InterfaceC3053bN1 interfaceC3053bN1 = (InterfaceC3053bN1) weakReference.get();
        if (interfaceC3053bN1 != null) {
            interfaceC3053bN1.f(this.c);
        }
        WeakReference weakReference2 = this.d;
        (weakReference2 != null ? weakReference2 : null).clear();
    }
}
