package defpackage;

import android.content.Context;
import android.media.AudioManager;
import java.io.Serializable;

/* renamed from: Bv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0190Bv extends DS {
    public C0398Dv Q;
    public Context R;
    public Object S;
    public Object T;
    public Serializable U;
    public AudioManager V;
    public String W;
    public long X;
    public long Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ C0398Dv a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0190Bv(C0398Dv c0398Dv, CS cs) {
        super(cs);
        this.a0 = c0398Dv;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return this.a0.l(null, null, false, 0L, null, null, this);
    }
}
