package defpackage;

import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class YS2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C2379Ww1 c2379Ww1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        int i3;
        String f;
        String str;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        to.d0(-1369836685);
        if ((i & 14) == 0) {
            i2 = i | (to.g(c2379Ww1) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if (((i2 | 384) & 731) == 146 && to.F()) {
            to.V();
            interfaceC0439Ef03 = interfaceC0439Ef02;
        } else {
            to.b0(-733708782);
            int i4 = c2379Ww1.a;
            int C = AbstractC8195vw.C(i4);
            InterfaceC0439Ef0 interfaceC0439Ef04 = null;
            int i5 = R.string.toolsui_play_conn_connecting;
            switch (C) {
                case 0:
                case 4:
                    i3 = -342692353;
                    break;
                case 1:
                    f = AT0.f(to, -342689473, R.string.toolsui_play_conn_unlicensed, to, false);
                    to.r(false);
                    if (f == null) {
                        boolean z = true;
                        if (i4 != 5 && i4 != 1 && i4 != 4) {
                            z = false;
                        }
                        if (i4 != 2) {
                            str = AT0.f(to, -1730485489, R.string.toolsui_play_retry, to, false);
                        } else {
                            to.b0(-2105380327);
                            to.r(false);
                            str = null;
                        }
                        AbstractC8082vT2.a(f, z, null, str, i4 != 2 ? interfaceC0439Ef0 : null, to, 0);
                        interfaceC0439Ef03 = null;
                        break;
                    } else {
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C3502dA1(c2379Ww1, interfaceC0439Ef0, interfaceC0439Ef04, i, 1);
                            return;
                        }
                        return;
                    }
                case 2:
                    i3 = -342686591;
                    i5 = R.string.toolsui_play_conn_switched_off;
                    break;
                case 3:
                    i3 = -342683809;
                    break;
                case 5:
                    to.b0(-2033589389);
                    to.r(false);
                    f = null;
                    to.r(false);
                    if (f == null) {
                    }
                    break;
                case 6:
                    i3 = -342681092;
                    i5 = R.string.toolsui_play_conn_waiting;
                    break;
                case 7:
                    i3 = -342678435;
                    i5 = R.string.toolsui_play_conn_replaced;
                    break;
                case 8:
                    to.b0(-2033007828);
                    String str2 = c2379Ww1.c;
                    if (TX2.b(str2, "licence_required")) {
                        f = AT0.f(to, -342674113, R.string.toolsui_play_conn_unlicensed, to, false);
                    } else if (TX2.b(str2, "suspended")) {
                        f = AT0.f(to, -342671650, R.string.toolsui_play_conn_suspended, to, false);
                    } else {
                        to.b0(-342669430);
                        f = p13.h(R.string.toolsui_play_conn_refused, new Object[]{str2}, to);
                        to.r(false);
                    }
                    to.r(false);
                    to.r(false);
                    if (f == null) {
                    }
                    break;
                default:
                    throw AbstractC5894mj.e(-342885238, to, false);
            }
            f = AT0.f(to, i3, i5, to, false);
            to.r(false);
            if (f == null) {
            }
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C3502dA1(c2379Ww1, interfaceC0439Ef0, interfaceC0439Ef03, i, 0);
        }
    }

    public static final void b(C0204By1 c0204By1, TO to, int i) {
        to.d0(-1859869176);
        AbstractC6793qJ2.b(c0204By1, new FS0(c0204By1, 1), to);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(c0204By1, i, 17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, boolean z, TO to, int i, int i2) {
        int i3;
        boolean z2;
        C5276kF1 v;
        to.d0(-1643314854);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            z2 = z;
            i3 |= to.h(z) ? 32 : 16;
            if ((i3 & 91) == 18 || !to.F()) {
                boolean z3 = i4 == 0 ? false : z2;
                AbstractC5833mT2.h(str, null, z3, false, AbstractC0547Fg0.O, null, to, (i3 & 14) | 24576 | ((i3 << 3) & 896), 42);
                z2 = z3;
            } else {
                to.V();
            }
            v = to.v();
            if (v == null) {
                v.d = new C8159vn(str, z2, i, i2, 2);
                return;
            }
            return;
        }
        z2 = z;
        if ((i3 & 91) == 18) {
        }
        if (i4 == 0) {
        }
        AbstractC5833mT2.h(str, null, z3, false, AbstractC0547Fg0.O, null, to, (i3 & 14) | 24576 | ((i3 << 3) & 896), 42);
        z2 = z3;
        v = to.v();
        if (v == null) {
        }
    }

    public static final String d(long j, TO to) {
        to.b0(813733051);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1833503291);
        boolean f = to.f(j);
        Object Q = to.Q();
        if (f || Q == OO.a) {
            Q = j <= 0 ? "" : DateFormat.getTimeFormat(context).format(new Date(j));
            to.l0(Q);
        }
        String str = (String) Q;
        to.r(false);
        to.r(false);
        return str;
    }

    public static final String e(String str, TO to) {
        String f;
        to.b0(1097820075);
        if (str.equals("snakes")) {
            f = AT0.f(to, -553869188, R.string.toolsui_gz_chip_snakes, to, false);
        } else {
            to.b0(-553867300);
            f = f(str, to);
            to.r(false);
        }
        to.r(false);
        return f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String f(String str, TO to) {
        int i;
        int i2;
        to.b0(-1336071545);
        switch (str.hashCode()) {
            case -1367590532:
                if (str.equals("carrom")) {
                    i = -1706116812;
                    i2 = R.string.toolsui_carrom_title;
                    str = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-1706114997);
                to.r(false);
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    i = -1706121164;
                    i2 = R.string.toolsui_snakes_title;
                    str = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-1706114997);
                to.r(false);
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    i = -1706118990;
                    i2 = R.string.toolsui_ludo_title;
                    str = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-1706114997);
                to.r(false);
                break;
            case 94627584:
                if (str.equals("chess")) {
                    i = -1706123373;
                    i2 = R.string.toolsui_games_chess;
                    str = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-1706114997);
                to.r(false);
                break;
            default:
                to.b0(-1706114997);
                to.r(false);
                break;
        }
        to.r(false);
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    public static final String g(EnumC0831Hz0 enumC0831Hz0, boolean z, String str, TO to) {
        int i;
        int i2;
        int i3;
        int i4;
        String f;
        int i5;
        int i6;
        to.b0(712550804);
        switch (enumC0831Hz0.ordinal()) {
            case 0:
                i = -2035670184;
                i2 = R.string.toolsui_play_inv_sending;
                f = AT0.f(to, i, i2, to, false);
                to.r(false);
                return f;
            case 1:
                to.b0(-2035667618);
                if (z) {
                    i3 = -2035667240;
                    i4 = R.string.toolsui_play_inv_ringing;
                } else {
                    i3 = -2035665479;
                    i4 = R.string.toolsui_play_inv_incoming;
                }
                f = AT0.f(to, i3, i4, to, false);
                to.r(false);
                to.r(false);
                return f;
            case 2:
                i = -2035662820;
                i2 = R.string.toolsui_play_inv_not_reached;
                f = AT0.f(to, i, i2, to, false);
                to.r(false);
                return f;
            case 3:
                i = -2035660167;
                i2 = R.string.toolsui_play_inv_accepted;
                f = AT0.f(to, i, i2, to, false);
                to.r(false);
                return f;
            case 4:
                i = -2035657607;
                i2 = R.string.toolsui_play_inv_declined;
                f = AT0.f(to, i, i2, to, false);
                to.r(false);
                return f;
            case 5:
                i = -2035655080;
                i2 = R.string.toolsui_play_inv_expired;
                f = AT0.f(to, i, i2, to, false);
                to.r(false);
                return f;
            case 6:
                i = -2035652518;
                i2 = R.string.toolsui_play_inv_cancelled;
                f = AT0.f(to, i, i2, to, false);
                to.r(false);
                return f;
            case 7:
                to.b0(1319372028);
                if (str != null) {
                    int hashCode = str.hashCode();
                    if (hashCode != -1548612125) {
                        if (hashCode != -1379079159) {
                            if (hashCode == -1313911455 && str.equals("timeout")) {
                                i5 = -2035646472;
                                i6 = R.string.toolsui_play_err_timeout;
                                f = AT0.f(to, i5, i6, to, false);
                            }
                        } else if (str.equals("old_app")) {
                            i5 = -2035640230;
                            i6 = R.string.toolsui_plobby_inv_old_app;
                            f = AT0.f(to, i5, i6, to, false);
                        }
                    } else if (str.equals("offline")) {
                        i5 = -2035648744;
                        i6 = R.string.toolsui_play_err_offline;
                        f = AT0.f(to, i5, i6, to, false);
                    }
                    to.r(false);
                    to.r(false);
                    return f;
                }
                to.b0(-2035638037);
                if (str == null) {
                    str = "";
                }
                f = p13.h(R.string.toolsui_play_inv_failed, new Object[]{str}, to);
                to.r(false);
                to.r(false);
                to.r(false);
                return f;
            default:
                throw AbstractC5894mj.e(-2035820409, to, false);
        }
    }

    public static final int[] h(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = AbstractC5216k03.j(((ZK) list.get(i)).a);
        }
        return iArr;
    }

    public static final float[] i(List list, List list2) {
        if (list == null) {
            return null;
        }
        float[] fArr = new float[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    public static final String j(C4628hf0 c4628hf0, TO to) {
        int i;
        int i2;
        String str;
        to.b0(2008742008);
        int ordinal = c4628hf0.c.ordinal();
        if (ordinal == 0) {
            i = 1405385427;
            i2 = R.string.toolsui_play_online;
        } else if (ordinal == 1) {
            i = 1405387636;
            i2 = R.string.toolsui_play_playing;
        } else {
            if (ordinal == 2) {
                to.b0(1405390369);
                if (c4628hf0.d > 0) {
                    to.b0(1405391023);
                    str = p13.h(R.string.toolsui_play_last_seen, new Object[]{DateUtils.getRelativeTimeSpanString(c4628hf0.d, System.currentTimeMillis(), 60000L).toString()}, to);
                    to.r(false);
                } else {
                    str = AT0.f(to, 1405397716, R.string.toolsui_play_offline, to, false);
                }
                to.r(false);
                to.r(false);
                return str;
            }
            if (ordinal != 3) {
                throw AbstractC5894mj.e(1405277351, to, false);
            }
            i = 1405399965;
            i2 = R.string.toolsui_play_presence_unknown;
        }
        str = AT0.f(to, i, i2, to, false);
        to.r(false);
        return str;
    }

    public static final C0204By1 k(TO to) {
        to.b0(221289800);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1307446357);
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = C0204By1.Y.n(context);
            to.l0(Q);
        }
        C0204By1 c0204By1 = (C0204By1) Q;
        to.r(false);
        to.r(false);
        return c0204By1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String l(AbstractC4701hx1 abstractC4701hx1, TO to) {
        int i;
        int i2;
        String h;
        int i3;
        int i4;
        int i5;
        int i6;
        to.b0(1680796317);
        String str = null;
        if (abstractC4701hx1 instanceof C4199fx1) {
            to.b0(-703980475);
            to.r(false);
        } else {
            if (abstractC4701hx1.equals(C3948ex1.a)) {
                i5 = -438349815;
                i6 = R.string.toolsui_play_err_offline;
            } else if (abstractC4701hx1.equals(C3948ex1.b)) {
                i5 = -438347159;
                i6 = R.string.toolsui_play_err_timeout;
            } else if (abstractC4701hx1 instanceof C3697dx1) {
                to.b0(-703756406);
                String str2 = ((C3697dx1) abstractC4701hx1).a;
                switch (str2.hashCode()) {
                    case -1625724613:
                        if (str2.equals("rate_limited")) {
                            i3 = -438334234;
                            i4 = R.string.toolsui_play_err_rate;
                            h = AT0.f(to, i3, i4, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case -1464539699:
                        if (str2.equals("licence_required")) {
                            i3 = -438326007;
                            i4 = R.string.toolsui_play_err_licence;
                            h = AT0.f(to, i3, i4, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case -906121128:
                        if (str2.equals("already")) {
                            i3 = -438331607;
                            i4 = R.string.toolsui_play_err_already;
                            h = AT0.f(to, i3, i4, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case -21437972:
                        if (str2.equals("blocked")) {
                            h = AT0.f(to, -438337111, R.string.toolsui_play_err_blocked, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case 102976443:
                        if (str2.equals("limit")) {
                            i3 = -438328953;
                            i4 = R.string.toolsui_play_err_limit;
                            h = AT0.f(to, i3, i4, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case 247578960:
                        if (str2.equals("room_closed")) {
                            i3 = -438323155;
                            i4 = R.string.toolsui_play_err_room_closed;
                            h = AT0.f(to, i3, i4, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case 1615526678:
                        if (str2.equals("not_found")) {
                            i3 = -438342869;
                            i4 = R.string.toolsui_play_err_not_found;
                            h = AT0.f(to, i3, i4, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    case 2112493609:
                        if (str2.equals("not_friends")) {
                            h = AT0.f(to, -438339955, R.string.toolsui_play_err_not_friends, to, false);
                            break;
                        }
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                    default:
                        to.b0(-438320913);
                        h = p13.h(R.string.toolsui_play_err_other, new Object[]{str2}, to);
                        to.r(false);
                        break;
                }
                str = h;
                to.r(false);
            } else {
                if (!(abstractC4701hx1 instanceof C4450gx1)) {
                    throw AbstractC5894mj.e(-438392904, to, false);
                }
                to.b0(-702924490);
                String str3 = ((C4450gx1) abstractC4701hx1).a;
                switch (str3.hashCode()) {
                    case -1396655211:
                        if (str3.equals("bad_id")) {
                            i = -438316696;
                            i2 = R.string.toolsui_play_err_bad_id;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -1330144858:
                        if (str3.equals("chat_empty")) {
                            to.b0(-702155195);
                            to.r(false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -1110784574:
                        if (str3.equals("chat_not_friends")) {
                            str = AT0.f(to, -438297043, R.string.toolsui_play_err_not_friends, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -1061534715:
                        if (str3.equals("chat_blocked")) {
                            str = AT0.f(to, -438294487, R.string.toolsui_play_err_blocked, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -994872697:
                        if (str3.equals("too_long")) {
                            i = -438309909;
                            i2 = R.string.toolsui_play_name_too_long;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -770025007:
                        if (str3.equals("too_short")) {
                            i = -438312308;
                            i2 = R.string.toolsui_play_name_too_short;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -434831701:
                        if (str3.equals("chat_bad_characters")) {
                            i = -438299700;
                            i2 = R.string.toolsui_play_chat_bad_chars;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case -350385368:
                        if (str3.equals("reserved")) {
                            i = -438304949;
                            i2 = R.string.toolsui_play_name_reserved;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case 3526476:
                        if (str3.equals("self")) {
                            i = -438314554;
                            i2 = R.string.toolsui_play_err_self;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case 1121866638:
                        if (str3.equals("chat_too_long")) {
                            i = -438302421;
                            i2 = R.string.toolsui_play_chat_too_long;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    case 1661681380:
                        if (str3.equals("bad_characters")) {
                            i = -438307348;
                            i2 = R.string.toolsui_play_name_bad_chars;
                            str = AT0.f(to, i, i2, to, false);
                            break;
                        }
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                    default:
                        to.b0(-438291442);
                        str = p13.h(R.string.toolsui_play_err_other, new Object[]{str3}, to);
                        to.r(false);
                        break;
                }
                to.r(false);
            }
            str = AT0.f(to, i5, i6, to, false);
        }
        to.r(false);
        return str;
    }

    public static final void m(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
