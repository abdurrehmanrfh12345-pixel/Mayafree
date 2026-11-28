package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* renamed from: nW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6093nW0 extends DS {
    public MayaForegroundService Q;
    public List R;
    public String S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6093nW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.a(this.U, null, this);
    }
}
