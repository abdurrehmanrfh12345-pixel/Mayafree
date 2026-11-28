package defpackage;

import android.os.PowerManager;
import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: wC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8262wC0 extends DS {
    public Object Q;
    public Object R;
    public PowerManager.WakeLock S;
    public MayaAccessibilityService T;
    public /* synthetic */ Object U;
    public final /* synthetic */ CC0 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8262wC0(CC0 cc0, CS cs) {
        super(cs);
        this.V = cc0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.c(null, this);
    }
}
