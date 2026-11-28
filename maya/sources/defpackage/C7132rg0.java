package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* renamed from: rg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7132rg0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7132rg0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7132rg0 c7132rg0 = (C7132rg0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7132rg0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7132rg0(this.R, cs);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0072. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.SoundPool$OnLoadCompleteListener, java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        LX2.c(obj);
        try {
            M92 m92 = C7882ug0.i;
            Boolean valueOf = Boolean.valueOf(this.R.getSharedPreferences("games_sound", 0).getBoolean("games_sound_on", true));
            m92.getClass();
            m92.j(null, valueOf);
            SoundPool build = new SoundPool.Builder().setMaxStreams(6).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).build();
            build.setOnLoadCompleteListener(new Object());
            C7882ug0.d = build;
            C2980b50 c2980b50 = EnumC3097bY1.p0;
            c2980b50.getClass();
            C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
            while (c2957b0.hasNext()) {
                EnumC3097bY1 enumC3097bY1 = (EnumC3097bY1) c2957b0.next();
                AtomicIntegerArray atomicIntegerArray = C7882ug0.e;
                int ordinal = enumC3097bY1.ordinal();
                Context context = this.R;
                switch (enumC3097bY1.ordinal()) {
                    case 0:
                        i = R.raw.sfx_chess_move;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 1:
                        i = R.raw.sfx_chess_capture;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 2:
                        i = R.raw.sfx_chess_castle;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 3:
                        i = R.raw.sfx_chess_check;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 4:
                        i = R.raw.sfx_dice_roll;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 5:
                        i = R.raw.sfx_dice_six;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 6:
                        i = R.raw.sfx_token_step;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 7:
                        i = R.raw.sfx_ludo_cut;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 8:
                        i = R.raw.sfx_token_home;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 9:
                        i = R.raw.sfx_snake_bite;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 10:
                        i = R.raw.sfx_ladder_climb;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 11:
                        i = R.raw.sfx_carrom_strike;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 12:
                        i = R.raw.sfx_carrom_clack;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case TYPE_UINT32_VALUE:
                        i = R.raw.sfx_carrom_wall;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case TYPE_ENUM_VALUE:
                        i = R.raw.sfx_carrom_pocket;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 15:
                        i = R.raw.sfx_queen_pocket;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 16:
                        i = R.raw.sfx_foul;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case TYPE_SINT32_VALUE:
                        i = R.raw.sfx_win;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case TYPE_SINT64_VALUE:
                        i = R.raw.sfx_lose;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        i = R.raw.sfx_draw;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 20:
                        i = R.raw.sfx_match_found;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 21:
                        i = R.raw.sfx_turn_ping;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 22:
                        i = R.raw.sfx_msg_pop;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 23:
                        i = R.raw.sfx_button_tap;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        i = R.raw.sfx_count_tick;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    case 25:
                        i = R.raw.sfx_count_go;
                        atomicIntegerArray.set(ordinal, build.load(context, i, 1));
                    default:
                        throw new RuntimeException();
                }
            }
        } catch (Throwable unused) {
            C7882ug0 c7882ug0 = C7882ug0.a;
            C7882ug0.d = null;
            C7882ug0.c.set(false);
        }
        return C0589Fq2.a;
    }
}
