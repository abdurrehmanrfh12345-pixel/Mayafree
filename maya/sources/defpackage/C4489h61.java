package defpackage;

import android.media.MediaPlayer;
import android.os.SystemClock;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.io.Serializable;

/* renamed from: h61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4489h61 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C4489h61(EnumC7155rm enumC7155rm, C7940uu2 c7940uu2, C8190vu2 c8190vu2) {
        this.a = 2;
        this.c = c7940uu2;
        this.b = enumC7155rm;
        this.d = c8190vu2;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.a) {
            case 0:
                EnumC7155rm enumC7155rm = (EnumC7155rm) this.b;
                E61 e61 = (E61) this.c;
                MayaWallpaperService mayaWallpaperService = (MayaWallpaperService) this.d;
                File file = W5.a;
                StringBuilder q = AbstractC5894mj.q("WALLPAPER player error ", i, enumC7155rm.N, " what=", " extra=");
                q.append(i2);
                W5.c(q.toString());
                e61.d = null;
                if (e61.e == enumC7155rm) {
                    e61.e = null;
                }
                if (!e61.F) {
                    e61.F = true;
                    C6906qm c6906qm = e61.s;
                    if (c6906qm != null) {
                        KX2.d(e61.x, AbstractC7349sY.b, 0, new C8489x61(c6906qm, mayaWallpaperService, e61, null), 2);
                    }
                }
                return true;
            case 1:
                AbstractC9070zQ2.b((MediaPlayer[]) this.b, (InterfaceC1367Nd1) this.c);
                ((InterfaceC1367Nd1) this.d).setValue(Boolean.TRUE);
                return true;
            default:
                C7940uu2 c7940uu2 = (C7940uu2) this.c;
                if (c7940uu2.c == mediaPlayer) {
                    C8190vu2 c8190vu2 = (C8190vu2) this.d;
                    boolean z = c7940uu2 == c8190vu2.U;
                    boolean z2 = c7940uu2.f;
                    String str = c8190vu2.Q;
                    StringBuilder sb = new StringBuilder("AVATAR player error clip=");
                    EnumC7155rm enumC7155rm2 = (EnumC7155rm) this.b;
                    AbstractC6454oy.h(i, enumC7155rm2.N, " what=", " extra=", sb);
                    sb.append(i2);
                    sb.append(" front=");
                    sb.append(z);
                    sb.append(" loading=");
                    sb.append(z2);
                    sb.append(" slot=");
                    sb.append(c7940uu2.b);
                    sb.append(" ");
                    sb.append(str);
                    W5.c(sb.toString());
                    c8190vu2.e(c7940uu2);
                    if (z) {
                        InterfaceC0439Ef0 interfaceC0439Ef0 = c8190vu2.O;
                        if (interfaceC0439Ef0 != null) {
                            interfaceC0439Ef0.a();
                        }
                    } else {
                        c8190vu2.b(enumC7155rm2, SystemClock.uptimeMillis());
                    }
                }
                return true;
        }
    }

    public /* synthetic */ C4489h61(Serializable serializable, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = serializable;
        this.c = obj;
        this.d = obj2;
    }
}
