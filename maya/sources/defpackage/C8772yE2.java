package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* renamed from: yE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8772yE2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2928at R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ContentResolver U;
    public final /* synthetic */ Uri V;
    public final /* synthetic */ C4332gU W;
    public final /* synthetic */ InterfaceC5262kC X;
    public final /* synthetic */ Context Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8772yE2(ContentResolver contentResolver, Uri uri, C4332gU c4332gU, C4181ft c4181ft, Context context, CS cs) {
        super(2, cs);
        this.U = contentResolver;
        this.V = uri;
        this.W = c4332gU;
        this.X = c4181ft;
        this.Y = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8772yE2) r((CS) obj2, (InterfaceC1151Lb0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8772yE2 c8772yE2 = new C8772yE2(this.U, this.V, this.W, (C4181ft) this.X, this.Y, cs);
        c8772yE2.T = obj;
        return c8772yE2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:9:0x0042, B:14:0x0052, B:16:0x005a, B:25:0x002b, B:27:0x003c), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007a -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1151Lb0 interfaceC1151Lb0;
        C2928at it;
        InterfaceC1151Lb0 interfaceC1151Lb02;
        Object b;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C4332gU c4332gU = this.W;
        ContentResolver contentResolver = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                interfaceC1151Lb0 = (InterfaceC1151Lb0) this.T;
                contentResolver.registerContentObserver(this.V, false, c4332gU);
                it = this.X.iterator();
                this.T = interfaceC1151Lb0;
                this.R = it;
                this.S = 1;
                b = it.b(this);
                if (b == enumC7579tT) {
                }
            } else if (i == 1) {
                it = this.R;
                interfaceC1151Lb02 = (InterfaceC1151Lb0) this.T;
                LX2.c(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.R;
                interfaceC1151Lb02 = (InterfaceC1151Lb0) this.T;
                LX2.c(obj);
                interfaceC1151Lb0 = interfaceC1151Lb02;
                this.T = interfaceC1151Lb0;
                this.R = it;
                this.S = 1;
                b = it.b(this);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1151Lb02 = interfaceC1151Lb0;
                obj = b;
                if (((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(c4332gU);
                    return C0589Fq2.a;
                }
                it.c();
                Float f = new Float(Settings.Global.getFloat(this.Y.getContentResolver(), "animator_duration_scale", 1.0f));
                this.T = interfaceC1151Lb02;
                this.R = it;
                this.S = 2;
                if (interfaceC1151Lb02.n(f, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1151Lb0 = interfaceC1151Lb02;
                this.T = interfaceC1151Lb0;
                this.R = it;
                this.S = 1;
                b = it.b(this);
                if (b == enumC7579tT) {
                }
            }
        } catch (Throwable th) {
            contentResolver.unregisterContentObserver(c4332gU);
            throw th;
        }
    }
}
