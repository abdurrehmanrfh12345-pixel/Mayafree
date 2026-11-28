package defpackage;

import android.media.MediaPlayer;

/* renamed from: tn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7662tn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U;
    public final /* synthetic */ C8162vn2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7662tn2(int i, C8162vn2 c8162vn2, CS cs) {
        super(2, cs);
        this.U = i;
        this.V = c8162vn2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7662tn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7662tn2 c7662tn2 = new C7662tn2(this.U, this.V, cs);
        c7662tn2.T = obj;
        return c7662tn2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:5|6|7|8|9|(1:36)|11|(2:15|(1:17)(3:19|20|(13:24|25|26|(1:28)|29|(1:31)|6|7|8|9|(0)|11|(3:13|15|(0)(0)))))|34|35) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:26:0x006c, B:28:0x0070), top: B:25:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {all -> 0x003c, blocks: (B:9:0x0085, B:36:0x0089), top: B:8:0x0085 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0080 -> B:6:0x0015). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        long currentTimeMillis;
        long j;
        InterfaceC7329sT interfaceC7329sT2;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            currentTimeMillis = (this.U * 1000) + System.currentTimeMillis();
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
            this.V.j();
            return C0589Fq2.a;
        }
        if (i == 1) {
            j = this.R;
            interfaceC7329sT2 = (InterfaceC7329sT) this.T;
            LX2.c(obj);
            if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                mediaPlayer = this.V.h;
                if (mediaPlayer != null) {
                }
                this.T = interfaceC7329sT2;
                this.R = j;
                this.S = 2;
                if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                }
                interfaceC7329sT = interfaceC7329sT2;
                currentTimeMillis = j;
                mediaPlayer2 = this.V.h;
                if (mediaPlayer2 != null) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
            }
            this.V.j();
            return C0589Fq2.a;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = this.R;
        interfaceC7329sT2 = (InterfaceC7329sT) this.T;
        LX2.c(obj);
        interfaceC7329sT = interfaceC7329sT2;
        currentTimeMillis = j;
        mediaPlayer2 = this.V.h;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(1.0f, 1.0f);
        }
        if (AbstractC5815mP0.d(interfaceC7329sT) && System.currentTimeMillis() < currentTimeMillis) {
            this.T = interfaceC7329sT;
            this.R = currentTimeMillis;
            this.S = 1;
            if (AbstractC4040fJ2.d(7000L, this) != enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC7329sT2 = interfaceC7329sT;
            j = currentTimeMillis;
            if (AbstractC5815mP0.d(interfaceC7329sT2) && System.currentTimeMillis() < j) {
                mediaPlayer = this.V.h;
                if (mediaPlayer != null) {
                    mediaPlayer.setVolume(0.0f, 0.0f);
                }
                this.T = interfaceC7329sT2;
                this.R = j;
                this.S = 2;
                if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC7329sT = interfaceC7329sT2;
                currentTimeMillis = j;
                mediaPlayer2 = this.V.h;
                if (mediaPlayer2 != null) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    this.T = interfaceC7329sT;
                    this.R = currentTimeMillis;
                    this.S = 1;
                    if (AbstractC4040fJ2.d(7000L, this) != enumC7579tT) {
                    }
                }
            }
        }
        this.V.j();
        return C0589Fq2.a;
    }
}
