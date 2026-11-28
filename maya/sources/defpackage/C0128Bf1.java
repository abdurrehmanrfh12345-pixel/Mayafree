package defpackage;

import java.util.LinkedHashMap;

/* renamed from: Bf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0128Bf1 {
    public static final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(AbstractC0024Af1 abstractC0024Af1) {
        String b2 = AbstractC5297kK2.b(abstractC0024Af1.getClass());
        if (b2.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        LinkedHashMap linkedHashMap = this.a;
        AbstractC0024Af1 abstractC0024Af12 = (AbstractC0024Af1) linkedHashMap.get(b2);
        if (TX2.b(abstractC0024Af12, abstractC0024Af1)) {
            return;
        }
        boolean z = false;
        if (abstractC0024Af12 != null && abstractC0024Af12.b) {
            z = true;
        }
        if (!(!z)) {
            throw new IllegalStateException(("Navigator " + abstractC0024Af1 + " is replacing an already attached " + abstractC0024Af12).toString());
        }
        if (!abstractC0024Af1.b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + abstractC0024Af1 + " is already attached to another NavController").toString());
    }

    public final AbstractC0024Af1 b(String str) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        AbstractC0024Af1 abstractC0024Af1 = (AbstractC0024Af1) this.a.get(str);
        if (abstractC0024Af1 != null) {
            return abstractC0024Af1;
        }
        throw new IllegalStateException(AbstractC1815Rl1.g("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
