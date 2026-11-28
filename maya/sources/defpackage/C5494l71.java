package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import java.io.File;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: l71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5494l71 implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("media_play_pause", "media_next", "media_previous", "media_stop");

    public C5494l71(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("media_play_pause"), C0573Fm2.a("media_next"), C0573Fm2.a("media_previous"), C0573Fm2.a("media_stop"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00a3, code lost:
    
        if (r20.equals("media_stop") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x00a7, code lost:
    
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x00b1, code lost:
    
        if (r20.equals("media_next") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x00b5, code lost:
    
        r2 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x00e9, code lost:
    
        if (r2.equals("start") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x01bd, code lost:
    
        r2 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x00f3, code lost:
    
        if (r2.equals("pause") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x016d, code lost:
    
        r2 = defpackage.L61.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x00fd, code lost:
    
        if (r2.equals("chalu") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0107, code lost:
    
        if (r2.equals("stop") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0111, code lost:
    
        if (r2.equals("skip") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x011b, code lost:
    
        if (r2.equals("roko") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0125, code lost:
    
        if (r2.equals("prev") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x01b0, code lost:
    
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x012f, code lost:
    
        if (r2.equals("play") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0139, code lost:
    
        if (r2.equals("next") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0143, code lost:
    
        if (r2.equals("band") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x014d, code lost:
    
        if (r2.equals("back") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0157, code lost:
    
        if (r2.equals("agli") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0161, code lost:
    
        if (r2.equals("agla") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x016a, code lost:
    
        if (r2.equals("rok") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0175, code lost:
    
        if (r2.equals("") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x018a, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x017e, code lost:
    
        if (r2.equals("pichhla") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0187, code lost:
    
        if (r2.equals("toggle") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0192, code lost:
    
        if (r2.equals("resume") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x019b, code lost:
    
        if (r2.equals("pichli") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x01a4, code lost:
    
        if (r2.equals("pichla") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x01ad, code lost:
    
        if (r2.equals("previous") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x01b8, code lost:
    
        if (r2.equals("chalao") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x01c5, code lost:
    
        if (r20.equals("media_previous") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02db, code lost:
    
        if (r0 == false) goto L215;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0324 A[Catch: Exception -> 0x0313, TryCatch #3 {Exception -> 0x0313, blocks: (B:17:0x030a, B:24:0x0303, B:39:0x0324, B:40:0x035c, B:43:0x0368, B:45:0x0375, B:48:0x0379), top: B:16:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0368 A[Catch: Exception -> 0x0313, TRY_ENTER, TryCatch #3 {Exception -> 0x0313, blocks: (B:17:0x030a, B:24:0x0303, B:39:0x0324, B:40:0x035c, B:43:0x0368, B:45:0x0375, B:48:0x0379), top: B:16:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0375 A[Catch: Exception -> 0x0313, TryCatch #3 {Exception -> 0x0313, blocks: (B:17:0x030a, B:24:0x0303, B:39:0x0324, B:40:0x035c, B:43:0x0368, B:45:0x0375, B:48:0x0379), top: B:16:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0231 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /* JADX WARN: Type inference failed for: r0v6, types: [org.json.JSONObject, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v74, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0307 -> B:16:0x030a). Please report as a decompilation issue!!! */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C5244k71 c5244k71;
        EnumC7579tT enumC7579tT;
        int i;
        ?? r2;
        L61 l61;
        String obj;
        C5494l71 c5494l71;
        L61 l612;
        AudioManager audioManager;
        boolean isMusicActive;
        int ordinal;
        int i2;
        int i3;
        L61 l613;
        boolean z;
        String str2;
        AG2 ag2;
        int ordinal2;
        boolean z2;
        boolean isMusicActive2;
        L61 l614;
        AudioManager audioManager2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        try {
            if (cs instanceof C5244k71) {
                c5244k71 = (C5244k71) cs;
                int i4 = c5244k71.X;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c5244k71.X = i4 - Integer.MIN_VALUE;
                    Object obj2 = c5244k71.V;
                    enumC7579tT = EnumC7579tT.N;
                    i = c5244k71.X;
                    L61 l615 = L61.N;
                    L61 l616 = L61.P;
                    String str3 = "error";
                    if (i != 0) {
                        LX2.c(obj2);
                        String optString = jSONObject.optString("action");
                        int hashCode = str.hashCode();
                        L61 l617 = L61.R;
                        L61 l618 = L61.Q;
                        L61 l619 = L61.S;
                        switch (hashCode) {
                            case -1583407886:
                                break;
                            case 718515302:
                                if (str.equals("media_play_pause")) {
                                    String lowerCase = (optString == null || (obj = AbstractC1564Pa2.s0(optString).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
                                    if (lowerCase == null) {
                                        lowerCase = "";
                                    }
                                    switch (lowerCase.hashCode()) {
                                        case -1361638530:
                                            break;
                                        case -1273775369:
                                            break;
                                        case -988479981:
                                            break;
                                        case -988479973:
                                            break;
                                        case -934426579:
                                            break;
                                        case -868304044:
                                            break;
                                        case -578111745:
                                            break;
                                        case 0:
                                            break;
                                        case 113102:
                                            break;
                                        case 2992155:
                                            break;
                                        case 2992163:
                                            break;
                                        case 3015911:
                                            break;
                                        case 3016245:
                                            break;
                                        case 3377907:
                                            break;
                                        case 3443508:
                                            break;
                                        case 3449395:
                                            break;
                                        case 3506273:
                                            break;
                                        case 3532159:
                                            break;
                                        case 3540994:
                                            break;
                                        case 94623525:
                                            break;
                                        case 106440182:
                                            break;
                                        case 109757538:
                                            break;
                                    }
                                }
                                l61 = null;
                                break;
                            case 1939677806:
                                break;
                            case 1939840893:
                                break;
                            default:
                                l61 = null;
                                break;
                        }
                        if (l61 == null) {
                            if (!this.b.contains(str)) {
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            }
                            JSONObject s = AbstractC8195vw.s("success", "message", "action samajh nahi aaya — play, pause ya toggle bolo.", false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s;
                            }
                            s.put("_reason", "needs_input");
                            return s;
                        }
                        if (l61 == l618 || l61 == l617) {
                            LG2 lg2 = LG2.a;
                            int i5 = l61 == l618 ? 1 : -1;
                            c5244k71.Q = this;
                            c5244k71.R = l61;
                            c5244k71.X = 1;
                            Object g = lg2.g(this.a, i5, c5244k71);
                            if (g == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5494l71 = this;
                            L61 l6110 = l61;
                            obj2 = g;
                            l612 = l6110;
                        } else {
                            c5494l71 = this;
                            l612 = l61;
                            audioManager = (AudioManager) c5494l71.a.getSystemService("audio");
                            isMusicActive = audioManager.isMusicActive();
                            if (isMusicActive && l612 != l615 && l612 != l616) {
                                int ordinal3 = l612.ordinal();
                                if (ordinal3 != 0) {
                                    if (ordinal3 != 1) {
                                        if (ordinal3 != 2) {
                                            if (ordinal3 == 3 || ordinal3 == 4) {
                                                str2 = "Abhi koi gaana ya video chal hi nahi raha, isliye track badalne ko kuch nahi hai. Pehle play_song ya youtube_search_and_play se kuch chalao.";
                                                JSONObject s2 = AbstractC8195vw.s("success", "message", str2, false);
                                                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                                    s2.put("_reason", "nothing_to_do");
                                                }
                                                return s2;
                                            }
                                            if (ordinal3 != 5) {
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                    str2 = "Abhi kuch baj hi nahi raha — pause/band karne ko kuch nahi hai.";
                                    JSONObject s22 = AbstractC8195vw.s("success", "message", str2, false);
                                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                    }
                                    return s22;
                                }
                                str2 = "Koi player active nahi hai jo resume ho sake — kuch chala NAHI. User ne gaane ka naam liya ho to play_song se chalao; sirf 'gaana chalao/bajao' kaha ho to play_favorite_song.";
                                JSONObject s222 = AbstractC8195vw.s("success", "message", str2, false);
                                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                }
                                return s222;
                            }
                            ordinal = l612.ordinal();
                            if (ordinal == 0) {
                                i2 = 126;
                            } else if (ordinal == 1) {
                                i2 = 127;
                            } else if (ordinal == 2) {
                                i2 = 85;
                            } else if (ordinal == 3) {
                                i2 = 87;
                            } else if (ordinal == 4) {
                                i2 = 88;
                            } else {
                                if (ordinal != 5) {
                                    throw new RuntimeException();
                                }
                                i2 = 86;
                            }
                            audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i2));
                            audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i2));
                            c5244k71.Q = l612;
                            c5244k71.R = audioManager;
                            c5244k71.S = isMusicActive;
                            i3 = 2;
                            c5244k71.X = 2;
                            if (AbstractC4040fJ2.d(600L, c5244k71) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            l613 = l612;
                            z = isMusicActive;
                            ordinal2 = l613.ordinal();
                            if (ordinal2 != 0) {
                            }
                            z2 = true;
                            isMusicActive2 = audioManager.isMusicActive();
                            l614 = l613;
                            audioManager2 = audioManager;
                            z3 = z;
                            z4 = z2;
                            j = 600;
                            if (isMusicActive2 != z4) {
                            }
                            String str4 = str3;
                            if (j > 600) {
                            }
                            CP2 g2 = AbstractC6890qi.g(l614, z3, isMusicActive2);
                            z5 = g2 instanceof M61;
                            String str5 = (String) g2.N;
                            if (!z5) {
                            }
                        }
                    } else if (i == 1) {
                        l612 = (L61) c5244k71.R;
                        c5494l71 = (C5494l71) c5244k71.Q;
                        LX2.c(obj2);
                    } else if (i == 2) {
                        z = c5244k71.S;
                        audioManager = (AudioManager) c5244k71.R;
                        L61 l6111 = (L61) c5244k71.Q;
                        LX2.c(obj2);
                        l613 = l6111;
                        i3 = 2;
                        ordinal2 = l613.ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 != 1) {
                                if (ordinal2 != i3) {
                                    if (ordinal2 != 3 && ordinal2 != 4) {
                                        if (ordinal2 != 5) {
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                                isMusicActive2 = audioManager.isMusicActive();
                                l614 = l613;
                                audioManager2 = audioManager;
                                z3 = z;
                                z4 = z2;
                                j = 600;
                                if (isMusicActive2 != z4) {
                                }
                                String str42 = str3;
                                if (j > 600) {
                                }
                                CP2 g22 = AbstractC6890qi.g(l614, z3, isMusicActive2);
                                z5 = g22 instanceof M61;
                                String str52 = (String) g22.N;
                                if (!z5) {
                                }
                            }
                            z2 = false;
                            isMusicActive2 = audioManager.isMusicActive();
                            l614 = l613;
                            audioManager2 = audioManager;
                            z3 = z;
                            z4 = z2;
                            j = 600;
                            if (isMusicActive2 != z4) {
                            }
                            String str422 = str3;
                            if (j > 600) {
                            }
                            CP2 g222 = AbstractC6890qi.g(l614, z3, isMusicActive2);
                            z5 = g222 instanceof M61;
                            String str522 = (String) g222.N;
                            if (!z5) {
                            }
                        }
                        z2 = true;
                        isMusicActive2 = audioManager.isMusicActive();
                        l614 = l613;
                        audioManager2 = audioManager;
                        z3 = z;
                        z4 = z2;
                        j = 600;
                        if (isMusicActive2 != z4) {
                        }
                        String str4222 = str3;
                        if (j > 600) {
                        }
                        CP2 g2222 = AbstractC6890qi.g(l614, z3, isMusicActive2);
                        z5 = g2222 instanceof M61;
                        String str5222 = (String) g2222.N;
                        if (!z5) {
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c5244k71.U;
                        z4 = c5244k71.T;
                        boolean z6 = c5244k71.S;
                        audioManager2 = (AudioManager) c5244k71.R;
                        l614 = (L61) c5244k71.Q;
                        LX2.c(obj2);
                        z3 = z6;
                        String str6 = "error";
                        long j2 = 200;
                        try {
                            j += j2;
                            str3 = str6;
                            isMusicActive2 = audioManager2.isMusicActive();
                            if (isMusicActive2 != z4 || j >= 2500) {
                                String str42222 = str3;
                                if (j > 600) {
                                    File file = W5.a;
                                    W5.c("MEDIA key=" + l614.name().toLowerCase(Locale.ROOT) + " before=" + z3 + " after=" + isMusicActive2 + " waited_ms=" + j);
                                }
                                CP2 g22222 = AbstractC6890qi.g(l614, z3, isMusicActive2);
                                z5 = g22222 instanceof M61;
                                String str52222 = (String) g22222.N;
                                if (!z5) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    jSONObject2.put("message", str52222);
                                    return jSONObject2;
                                }
                                r2 = g22222 instanceof O61;
                                try {
                                    if (r2 != 0) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("success", false);
                                        jSONObject3.put("message", str52222);
                                        if (AbstractC2396Xa2.p(str42222)) {
                                            return jSONObject3;
                                        }
                                        jSONObject3.put("_reason", str42222);
                                        return jSONObject3;
                                    }
                                    if (!(g22222 instanceof N61)) {
                                        throw new RuntimeException();
                                    }
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("success", false);
                                    jSONObject4.put("message", str52222);
                                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                                        return jSONObject4;
                                    }
                                    jSONObject4.put("_reason", "nothing_to_do");
                                    return jSONObject4;
                                } catch (Exception e) {
                                    e = e;
                                    ?? s3 = AbstractC8195vw.s("success", "message", "Media control fail: ".concat(e.getClass().getSimpleName()), false);
                                    if (AbstractC2396Xa2.p(r2)) {
                                    }
                                }
                            } else {
                                try {
                                    c5244k71.Q = l614;
                                    c5244k71.R = audioManager2;
                                    c5244k71.S = z3;
                                    c5244k71.T = z4;
                                    c5244k71.U = j;
                                    c5244k71.X = 3;
                                    str6 = str3;
                                    j2 = 200;
                                    if (AbstractC4040fJ2.d(200L, c5244k71) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    j += j2;
                                    str3 = str6;
                                    isMusicActive2 = audioManager2.isMusicActive();
                                    if (isMusicActive2 != z4) {
                                    }
                                    String str422222 = str3;
                                    if (j > 600) {
                                    }
                                    CP2 g222222 = AbstractC6890qi.g(l614, z3, isMusicActive2);
                                    z5 = g222222 instanceof M61;
                                    String str522222 = (String) g222222.N;
                                    if (!z5) {
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    str6 = str3;
                                    r2 = str6;
                                    ?? s32 = AbstractC8195vw.s("success", "message", "Media control fail: ".concat(e.getClass().getSimpleName()), false);
                                    if (AbstractC2396Xa2.p(r2)) {
                                        return s32;
                                    }
                                    s32.put("_reason", r2);
                                    return s32;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            r2 = str6;
                            ?? s322 = AbstractC8195vw.s("success", "message", "Media control fail: ".concat(e.getClass().getSimpleName()), false);
                            if (AbstractC2396Xa2.p(r2)) {
                            }
                        }
                    }
                    ag2 = (AG2) obj2;
                    if (ag2 != null) {
                        return JU2.d("", ag2);
                    }
                    audioManager = (AudioManager) c5494l71.a.getSystemService("audio");
                    isMusicActive = audioManager.isMusicActive();
                    if (isMusicActive) {
                    }
                    ordinal = l612.ordinal();
                    if (ordinal == 0) {
                    }
                    audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i2));
                    audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i2));
                    c5244k71.Q = l612;
                    c5244k71.R = audioManager;
                    c5244k71.S = isMusicActive;
                    i3 = 2;
                    c5244k71.X = 2;
                    if (AbstractC4040fJ2.d(600L, c5244k71) == enumC7579tT) {
                    }
                }
            }
            if (i != 0) {
            }
            ag2 = (AG2) obj2;
            if (ag2 != null) {
            }
            audioManager = (AudioManager) c5494l71.a.getSystemService("audio");
            isMusicActive = audioManager.isMusicActive();
            if (isMusicActive) {
            }
            ordinal = l612.ordinal();
            if (ordinal == 0) {
            }
            audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i2));
            audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i2));
            c5244k71.Q = l612;
            c5244k71.R = audioManager;
            c5244k71.S = isMusicActive;
            i3 = 2;
            c5244k71.X = 2;
            if (AbstractC4040fJ2.d(600L, c5244k71) == enumC7579tT) {
            }
        } catch (Exception e4) {
            e = e4;
            r2 = "error";
        }
        c5244k71 = new C5244k71(this, cs);
        Object obj22 = c5244k71.V;
        enumC7579tT = EnumC7579tT.N;
        i = c5244k71.X;
        L61 l6152 = L61.N;
        L61 l6162 = L61.P;
        String str32 = "error";
    }
}
