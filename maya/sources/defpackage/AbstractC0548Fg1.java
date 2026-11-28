package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Fg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0548Fg1 {
    public static final C7314sP0 a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final List e;
    public static final Set f;
    public static final Set g;
    public static final Set h;

    static {
        C0236Cg1 c0236Cg1 = new C0236Cg1(j("call kol kaul phone fon phon sim dial dail ring number nambar nanbar contact kontakt kantakt kontai"), j("llam ligar ligue ligu cham telef appel anruf chiam telepon panggil numer marca"), j("콜 전화 통화 불러 電話 コール かけて 呼ん 电话 呼叫 打给 โทร звон набер"));
        C0236Cg1 c0236Cg12 = new C0236Cg1(j("invite invait bula bulao bulaa khel khelo game gem chess ches ludo dost"), j("invit convid convoc einlad undang ajak jugar jogar spiel"), j("초대 招待 邀请 邀請 приглас"));
        C0236Cg1 c0236Cg13 = new C0236Cg1(j("match maich mach random rendom randam online onlain anjaan khiladi player khel khelo game gem chess ches ludo carrom karam saanp snake dhundh"), j("partida jugar jogar spiel aleator zufall online"), j("매치 랜덤 マッチ ランダム 匹配 随机 แมตช์ матч случайн"));
        C0236Cg1 c0236Cg14 = new C0236Cg1(j("bhej send sand sent reply ripla message mesej maisej messej msg sms mail mel patha share sheyar forward draft"), j("mensaj mensag messag envi manda mande respond respon nachricht schick send kirim pesan compart captura"), j("메시지 문자 보내 답장 전송 스크린샷 メッセージ 送っ 送信 返信 スクリーンショット スクショ 消息 信息 发送 發送 回复 ส่ง ข้อความ сообщ отправ"));
        C0236Cg1 c0236Cg15 = new C0236Cg1(j("post stor status stetas publish pablish upload aplod share sheyar daal laga"), j("public publi histori estado subir post status story"), j("포스트 스토리 올려 게시 ストーリー 投稿 アップ 发布 上传 โพสต์ опублик"));
        C0236Cg1 c0236Cg16 = new C0236Cg1(j("delete dilit dileet hata mita remove rimoov uninstall aninstal bhool bhul forget unpublish trash"), j("borr elimin apag desinstal exclu supprim losch cancell hapus quita delet"), j("삭제 지워 削除 消して 删除 刪除 ลบ удал"));
        C0236Cg1 c0236Cg17 = new C0236Cg1(j("deploy diploy publish pablish push merge marj online live laiv"), j("public publi despleg deploy"), j("배포 デプロイ 公開 部署 发布"));
        C0236Cg1 c0236Cg18 = new C0236Cg1(j("install instal instol download daunlod"), j("instal descarg baix telecharg herunter unduh"), j("설치 인스톨 다운로드 インストール ダウンロード 安装 下载 ติดตั้ง устан"));
        C0236Cg1 c0236Cg19 = new C0236Cg1(j("save sev contact kontakt kantakt kontai number nambar nanbar block blok naam nam"), j("contact guard salv numer bloque agreg anad adicion"), j("저장 연락처 번호 차단 保存 連絡先 番号 ブロック 联系人 号码"));
        C0236Cg1 c0236Cg110 = new C0236Cg1(j("reply ripla jawab javab javaab handle haindal sambhal auto oto"), j("respond respon contest automat"), j("답장 자동 返信 自動 回复 自动"));
        C0236Cg1 c0236Cg111 = new C0236Cg1(j("lock lok"), j("bloque bloqu pantalla tela apag sperr verrou blocc kunci lock trav"), j("락 록 잠가 잠궈 잠금 잠그 화면 스크린 ロック 画面 ディスプレイ スクリーン 锁 鎖 屏幕 ล็อก блок экран"));
        C0236Cg1 c0236Cg112 = new C0236Cg1(j("naam nam name nem bula"), j("nombre nome llamo llama chamo chama appell heiss nama nom"), j("이름 나메 네임 불러 名前 ネーム 呼ん 名字 ชื่อ имя зовут"));
        C0236Cg1 c0236Cg113 = new C0236Cg1(j("mode mod driving draiv draaiv silent sailent ring vibrat vaibret listen gaadi gadi"), j("modo mode modus conduc manej dirig silenc vibr drive driving"), j("모드 운전 드라이브 무음 진동 モード ドライブ 運転 マナー 模式 驾驶 静音 โหมด режим"));
        C0236Cg1 c0236Cg114 = new C0236Cg1(j("setting seting badal change chenj"), j("config ajust cambi mudar einstell param setting chang"), j("설정 바꿔 변경 設定 変更 变更 设置 更改 ตั้งค่า настрой"));
        C0236Cg1 c0236Cg115 = new C0236Cg1(j("guard gard gaard arm watchman nazar nigrani pehra"), j("guardi vigil proteg guard segur"), j("가드 경비 감시 ガード 警備 監視 守卫 监视"));
        C0236Cg1 c0236Cg116 = new C0236Cg1(j("awaaz awaz aawaz aavaaj avaz voice vois role rol chehra chehara face fes save sev"), j("voz voix stimm cara rostro visage gesicht guard salv"), j("목소리 얼굴 저장 声 顔 保存 声音 脸"));
        C7314sP0 c7314sP0 = new C7314sP0();
        a(c7314sP0, c0236Cg1, "make_call");
        a(c7314sP0, c0236Cg12, "play_invite");
        a(c7314sP0, c0236Cg13, "play_find_match");
        a(c7314sP0, c0236Cg14, "whatsapp_send_message whatsapp_send_to_number whatsapp_send_file send_screenshot send_sms send_email telegram_send_message telegram_send_file share_file share_text share_photo_with_everyone_in_it send_report send_lead_message reply_to_voice_note send_webhook play_message");
        a(c7314sP0, c0236Cg15, "post_story post_to_social post_photo_to_social publish_content schedule_post instagram facebook");
        a(c7314sP0, c0236Cg16, "delete_file uninstall_app whatsapp_delete_message delete_website unpublish_website forget_memory forget_face remove_voice drive_trash_file delete_macro delete_rule remove_favorite github_delete_file");
        a(c7314sP0, c0236Cg17, "deploy_website publish_to_github github_push_changes github_merge_pr");
        a(c7314sP0, c0236Cg18, "install_app install_apk");
        a(c7314sP0, c0236Cg19, "save_contact edit_contact block_number");
        a(c7314sP0, c0236Cg110, "whatsapp_handle_chat set_whatsapp_autoreply");
        a(c7314sP0, c0236Cg111, "lock_device");
        a(c7314sP0, c0236Cg112, "set_user_name");
        a(c7314sP0, c0236Cg113, "set_driving_mode set_listen_mode set_ringer_mode");
        a(c7314sP0, c0236Cg114, "maya_settings");
        a(c7314sP0, c0236Cg115, "disarm_guard");
        a(c7314sP0, c0236Cg116, "set_voice_role enroll_face");
        a = c7314sP0.b();
        b = AbstractC7835uU1.h("list", "get", "open");
        c = AbstractC7835uU1.h("confirm", "kanfarm", "konfarm", "kanpharm", "bata", "batao", "bataiye", "bataie", "bataen", "batayen", "batayiye", "boliye", "bolie", "bolo", "kahiye", "bataa", "bataao", "bataaie", "bataaiye", "bataaen", "kahie");
        d = AbstractC7835uU1.h("the", "and", "for", "you", "your", "hai", "mein", "par", "bhai", "sir", "new", "old", "home", "office", "mobile", "number", "whatsapp", "true", "false", "null", "jio", "airtel");
        e = TK.m(EnumC0444Eg1.Q, EnumC0444Eg1.R, EnumC0444Eg1.S, EnumC0444Eg1.T, EnumC0444Eg1.U);
        f = SK.t0(j("hai hain hae kya kyu kyun kyon kyoon nahi nahin nhi nai karo kar kro karna karne karke kardo karde kijiye kariye mujhe mujhko mera meri mere tum tumhe tumko tumhara tumhari aap aapka aapki aapko main mai hum ham humko hamara ko ka bhi toh yaar yar accha acha achha achcha theek thik bolo batao bata chalo chal kaise kaisa kaisi kaun kon haan han hanji wala wali wale hoga hogi raha rahi rahe diya diye gaya gayi gaye kuch kuchh abhi bhai bhaiya didi dekho dekh suno sun lagao laga chala chalao chalu bajao gana gaana gaane kaha kahan kahaan aur jao jaao dikhao dikha kholo khol band bandh bhejo bhej bhejna likho likh padho padh uthao utha hatao hata rakho rakh ruko ruk kab yahan wahan idhar udhar arre arey are mummy papa mama baba nana nani dada dadi chacha mausi bua wife husband mom dad uncle aunty screenshot screenshots jaan babu bas bus phir fir wapas vapas dobara thoda zyada jyada kitna kitni kitne baje samay kaam naam nam batti awaaz awaz aawaz kal aaj subah shaam raat din paisa paise rupaye sab sabhi koi kisi isko usko isse usse iska uska inka unka yeh woh yahi wahi matlab lekin magar kyunki chahiye chahie sakta sakti sakte paya payi hua hui hue tha thi hoon hun hota hoti hote liye lie wajah maya myra mayra jarvis friday venom hunter ami tumi apni koro korbe kore dao kemon achi achho ache hobe hoye jabe eta ota amar tomar kotha bhalo the are you what how please can will my and of this that it open play your with for be have has were what's it's i'm don't can't call send show tell set turn off hello hi hey yes yeah yep good bye wake up thank thanks stop start connect screen morning night sorry wait listen sleep go now not why who where when one two three four five music song video photo phone mobile message whatsapp youtube instagram facebook google chrome camera torch flashlight volume lock unlock search close back home next scroll click tap type delete save share download install app apps battery time date weather alarm reminder timer wifi bluetooth settings setting gallery contact contacts number sim website account password login email gmail file files folder game free fire pubg link online offline update sir madam mam bro brother sister friend love baby dear darling boss we they she him her them our their am been would could should there here from about just like want need know"));
        g = SK.t0(j("que quien como cuando donde por los las una uno unos unas pero porque muy bien gracias hola esta estas estan estoy esto eso ese esa aqui ahi alli ahora nada todo todos tambien tengo tiene tienes quiero quieres puedo puedes vamos manana senor senora usted ustedes ellos ella nosotros hacer hago haces hace dije dijo dicho bueno buena buenos buenas noches dias verdad entonces siempre nunca mucho mucha muchas muchos menos voce voces obrigado obrigada entao isso isto esse essa agora tudo boa noite meu minha seu sua nosso nossa estava foi vou fazer fazendo falar falando falei quer tenho tem tinha muito muita coisa gente amanha hoje ontem onde quando oui je il elle nous vous ils elles est sont suis c'est qu'est les une pour avec mais tres merci bonjour bonsoir d'accord quoi pourquoi voila alors aussi fait faire ich du sie wir ihr ist sind bin bist nicht und oder aber auch ein eine einen mit fur auf wie wer warum wenn dann doch noch schon sehr gut danke bitte nein jetzt hier kann kannst habe hast hat yang tidak untuk dengan saya mereka sudah belum akan dari terima kasih selamat pagi malam siapa kenapa bagaimana dimana kapan io lui lei noi voi loro sono siamo che dove perche anche molto bene grazie ciao allora questo questa quello quella abbiamo hanno fare detto"));
        h = SK.t0(j("no me a to se de par para es ya si ha he la lo tu mi le ke pe do na te o e os um uma dia bola sale come son sin ja di ho sei chi ki dan ada apa ini itu kita kami bisa ai da das die den dem der man mas tal mami papi amor casa solo sola mal mala bom nao ok okay non in on an as at so is was pas des dans mein wo er anda comment vai"));
    }

    public static final void a(C7314sP0 c7314sP0, C0236Cg1 c0236Cg1, String str) {
        Iterator it = j(str).iterator();
        while (it.hasNext()) {
            c7314sP0.put((String) it.next(), c0236Cg1);
        }
    }

    public static String b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) > 127) {
                String normalize = Normalizer.normalize(str, Normalizer.Form.NFD);
                StringBuilder sb = new StringBuilder(normalize.length());
                int length2 = normalize.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char charAt = normalize.charAt(i2);
                    if (768 > charAt || charAt >= 880) {
                        sb.append(charAt);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static boolean c(String str, String str2) {
        String obj;
        if (!a.containsKey(str)) {
            return false;
        }
        if (str.equals("maya_settings")) {
            return !SK.D(b, (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT));
        }
        return true;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            boolean z2 = g(charAt) == EnumC0444Eg1.N;
            if (z2 || (charAt == '\'' && sb.length() > 0)) {
                if (z2 && Character.isUpperCase(charAt) && z) {
                    e(sb, arrayList);
                }
                sb.append(Character.toLowerCase(charAt));
                z = z2 && Character.isLowerCase(charAt);
            } else {
                e(sb, arrayList);
                z = false;
            }
        }
        e(sb, arrayList);
        return arrayList;
    }

    public static final void e(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            String t0 = AbstractC1564Pa2.t0(sb.toString(), '\'');
            if (t0.length() > 0) {
                arrayList.add(t0);
            }
            sb.setLength(0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x00dc, code lost:
    
        if (r8.equals("kana") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x00e5, code lost:
    
        if (r8.equals("han") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x00ee, code lost:
    
        if (r8.equals("cjk") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0103, code lost:
    
        if (r8.equals("japanese") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x010f, code lost:
    
        if (r8.equals("korean") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x011b, code lost:
    
        r8 = defpackage.EnumC0444Eg1.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0118, code lost:
    
        if (r8.equals("hangul") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c7, code lost:
    
        if (r8.equals("chinese") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0106, code lost:
    
        r8 = defpackage.EnumC0444Eg1.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0185, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0340Dg1 f(String str, String str2) {
        EnumC0444Eg1 enumC0444Eg1;
        Iterator it;
        int i;
        String obj;
        int i2;
        int K;
        String str3 = str == null ? "" : str;
        int i3 = 0;
        if (AbstractC1564Pa2.K(str3, '<', 0, false, 6) >= 0) {
            StringBuilder sb = new StringBuilder(str3.length());
            int i4 = 0;
            while (i4 < str3.length()) {
                char charAt = str3.charAt(i4);
                if (charAt != '<' || (K = AbstractC1564Pa2.K(str3, '>', (i2 = i4 + 1), false, 4)) > i4 + 24 || i2 > K) {
                    sb.append(charAt);
                    i4++;
                } else {
                    sb.append(' ');
                    i4 = K + 1;
                }
            }
            str3 = sb.toString();
        }
        if (AbstractC2396Xa2.p(str3)) {
            return new C0340Dg1(1, "no-transcript");
        }
        int length = EnumC0444Eg1.values().length;
        int[] iArr = new int[length];
        int length2 = str3.length();
        for (int i5 = 0; i5 < length2; i5++) {
            EnumC0444Eg1 g2 = g(str3.charAt(i5));
            if (g2 != null) {
                int ordinal = g2.ordinal();
                iArr[ordinal] = iArr[ordinal] + 1;
            }
        }
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            i6 += iArr[i7];
        }
        if (i6 == 0) {
            return new C0340Dg1(1, "no-letters");
        }
        if (iArr[1] + iArr[2] >= 2) {
            return new C0340Dg1(2, "own-script");
        }
        EnumC0444Eg1 enumC0444Eg12 = null;
        String lowerCase = (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1224574327:
                    break;
                case -1125640956:
                    break;
                case -752730191:
                    break;
                case -177655481:
                    if (lowerCase.equals("cyrillic")) {
                        enumC0444Eg1 = EnumC0444Eg1.T;
                        break;
                    }
                    break;
                case 98532:
                    break;
                case 103061:
                    break;
                case 3284361:
                    break;
                case 3558812:
                    if (lowerCase.equals("thai")) {
                        enumC0444Eg1 = EnumC0444Eg1.S;
                        break;
                    }
                    break;
                case 746330349:
                    break;
            }
            int i8 = 0;
            for (EnumC0444Eg1 enumC0444Eg13 : e) {
                int i9 = iArr[enumC0444Eg13.ordinal()];
                if (i9 != 0) {
                    if (enumC0444Eg13 == enumC0444Eg1) {
                        return new C0340Dg1(2, "own-script");
                    }
                    i8 += i9;
                    if (enumC0444Eg12 == null || i9 > iArr[enumC0444Eg12.ordinal()]) {
                        enumC0444Eg12 = enumC0444Eg13;
                    }
                }
            }
            ArrayList d2 = d(str3);
            it = d2.iterator();
            i = 0;
            int i10 = 0;
            int i11 = 0;
            while (it.hasNext()) {
                String str4 = (String) it.next();
                String b2 = b(str4);
                if (f.contains(b2)) {
                    i++;
                } else {
                    int i12 = i3;
                    while (true) {
                        if (i12 < str4.length()) {
                            if (str4.charAt(i12) <= 127) {
                                i12++;
                            }
                        } else if (!h.contains(b2)) {
                            if (!g.contains(b2)) {
                                if (b2.length() >= 3) {
                                    i11++;
                                }
                            }
                        }
                    }
                    i3 = 0;
                }
            }
            if (i < 1) {
                return new C0340Dg1(2, "own-words");
            }
            boolean z = AbstractC1564Pa2.K(str3, (char) 191, 0, false, 6) >= 0 || AbstractC1564Pa2.K(str3, (char) 161, 0, false, 6) >= 0;
            return i8 >= 1 ? (i11 < 1 || i10 != 0 || z) ? new C0340Dg1(3, "script-".concat(enumC0444Eg12.name().toLowerCase(Locale.ROOT))) : new C0340Dg1(2, "latin-in-far") : (i10 >= 2 || (i10 >= 1 && z) || ((z && d2.size() >= 2) || (i10 >= 1 && d2.size() == 1))) ? new C0340Dg1(3, "latin-foreign") : new C0340Dg1(2, "latin-plain");
        }
        enumC0444Eg1 = null;
        int i82 = 0;
        while (r9.hasNext()) {
        }
        ArrayList d22 = d(str3);
        it = d22.iterator();
        i = 0;
        int i102 = 0;
        int i112 = 0;
        while (it.hasNext()) {
        }
        if (i < 1) {
        }
    }

    public static EnumC0444Eg1 g(char c2) {
        EnumC0444Eg1 enumC0444Eg1 = EnumC0444Eg1.N;
        if ('A' <= c2 && c2 < '[') {
            return enumC0444Eg1;
        }
        if ('a' <= c2 && c2 < '{') {
            return enumC0444Eg1;
        }
        if (192 <= c2 && c2 < 592 && c2 != 215 && c2 != 247) {
            return enumC0444Eg1;
        }
        if (7680 <= c2 && c2 < 7936) {
            return enumC0444Eg1;
        }
        if (128 > c2 || c2 >= 192) {
            if ((2304 <= c2 && c2 < 3584) || ((43232 <= c2 && c2 < 43264) || (7376 <= c2 && c2 < 7424))) {
                return EnumC0444Eg1.O;
            }
            if ((1536 <= c2 && c2 < 1792) || ((1872 <= c2 && c2 < 1920) || ((2208 <= c2 && c2 < 2304) || ((64336 <= c2 && c2 < 65024) || (65136 <= c2 && c2 < 65280))))) {
                return EnumC0444Eg1.P;
            }
            if ((44032 <= c2 && c2 < 55216) || ((4352 <= c2 && c2 < 4608) || (12592 <= c2 && c2 < 12688))) {
                return EnumC0444Eg1.Q;
            }
            if ((12352 <= c2 && c2 < 12544) || ((12784 <= c2 && c2 < 12800) || ((13312 <= c2 && c2 < 19904) || ((19968 <= c2 && c2 < 40960) || ((63744 <= c2 && c2 < 64256) || (65382 <= c2 && c2 < 65440)))))) {
                return EnumC0444Eg1.R;
            }
            if (3584 <= c2 && c2 < 3712) {
                return EnumC0444Eg1.S;
            }
            if (1024 <= c2 && c2 < 1328) {
                return EnumC0444Eg1.T;
            }
            if (Character.isLetter(c2)) {
                return EnumC0444Eg1.U;
            }
        }
        return null;
    }

    public static ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            boolean z2 = 'a' <= charAt && charAt < '{';
            boolean z3 = '0' <= charAt && charAt < ':';
            if (z2) {
                if (z) {
                    i(sb, arrayList);
                }
                sb.append(charAt);
                z = false;
            } else if (z3) {
                if (!z) {
                    i(sb, arrayList);
                }
                sb.append(charAt);
                z = true;
            } else {
                i(sb, arrayList);
            }
        }
        i(sb, arrayList);
        return arrayList;
    }

    public static final void i(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
            sb.setLength(0);
        }
    }

    public static ArrayList j(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
