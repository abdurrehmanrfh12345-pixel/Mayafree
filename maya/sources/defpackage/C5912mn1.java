package defpackage;

import com.getmaya.android.telemetry.OpsUploader;

/* renamed from: mn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5912mn1 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ OpsUploader R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5912mn1(OpsUploader opsUploader, CS cs) {
        super(cs);
        this.R = opsUploader;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return this.R.f(this);
    }
}
