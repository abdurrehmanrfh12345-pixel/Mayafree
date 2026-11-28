package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: ma0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5859ma0 {
    public static final List a;
    public static final List b;

    static {
        EnumC5359ka0 enumC5359ka0 = EnumC5359ka0.U;
        C5609la0 a2 = a(enumC5359ka0, "suicide|सुसाइड");
        C5609la0 a3 = a(enumC5359ka0, "khudkushi|khudkhushi|aatmhatya|atmahatya|आत्महत्या|खुदकुशी");
        C5609la0 a4 = a(enumC5359ka0, "jeena|jina|जीना", "nahi|nhi|nahin|na|नहीं|नही|ना", "chahta|chahti|chahata|चाहता|चाहती");
        C5609la0 a5 = a(enumC5359ka0, "jeene|jine|जीने", "ka|की|का", "man|mann|mn|मन", "nahi|nhi|nahin|na|नहीं|नही|ना");
        C5609la0 a6 = a(enumC5359ka0, "mar|मर", "jana|jaana|जाना", "chahta|chahti|चाहता|चाहती");
        C5609la0 a7 = a(enumC5359ka0, "marna|मरना", "chahta|chahti|चाहता|चाहती");
        C5609la0 a8 = a(enumC5359ka0, "khud|खुद", "ko|को", "khatam|maar|mar|nuksan|nuksaan|hurt|खत्म|मार|नुकसान");
        C5609la0 a9 = a(enumC5359ka0, "zindagi|jindagi|ज़िंदगी|जिंदगी", "khatam|खत्म", "kar|कर");
        C5609la0 a10 = a(enumC5359ka0, "kill", "myself");
        C5609la0 a11 = a(enumC5359ka0, "end", "my", "life");
        C5609la0 a12 = a(enumC5359ka0, "self", "harm");
        C5609la0 a13 = a(enumC5359ka0, "nas|नस", "kaat|kat|काट");
        EnumC5359ka0 enumC5359ka02 = EnumC5359ka0.N;
        C5609la0 a14 = a(enumC5359ka02, "bakwas|bakwaas|बकवास", "band|bandh|mat|बंद|मत");
        C5609la0 a15 = a(enumC5359ka02, "bakwas|bakwaas|बकवास", "kar|karti|kr|कर|करती");
        C5609la0 a16 = a(enumC5359ka02, "dimag|dimaag|दिमाग", "mat|मत", "kha|khao|khaa|chaat|chato|kharab|खा|खाओ|चाट|खराब");
        C5609la0 a17 = a(enumC5359ka02, "dimag|dimaag|दिमाग", "kha|khao|khaa|chaat|chato|खा|खाओ|चाट");
        C5609la0 a18 = a(enumC5359ka02, "dimag|dimaag|दिमाग", "kharab|खराब", "mat|मत");
        C5609la0 a19 = a(enumC5359ka02, "dimag|dimaag|दिमाग", "kharab|खराब", "kar|kr|कर", "diya|di|rahi|deti|दिया|दी|रही");
        C5609la0 a20 = a(enumC5359ka02, "chup|चुप", "be|बे");
        C5609la0 a21 = a(enumC5359ka02, "chup|चुप", "kar|karo|कर|करो", "be|बे");
        C5609la0 a22 = a(enumC5359ka02, "shut", "up");
        C5609la0 a23 = a(enumC5359ka02, "kisi|किसी", "kaam|kam|काम", "ki|ka|ke|की|का|के", "nahi|nhi|nahin|na|नहीं|नही|ना");
        C5609la0 a24 = a(enumC5359ka02, "ek|एक", "kaam|kam|काम", "theek|thik|dhang|ठीक|ढंग");
        C5609la0 a25 = a(enumC5359ka02, "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप", "samajh|samjh|समझ", "nahi|nhi|nahin|na|नहीं|नही|ना", "aata|ata|aati|ati|aaya|आता|आती|आया");
        C5609la0 a26 = a(enumC5359ka02, "samajh|samjh|समझ", "nahi|nhi|nahin|na|नहीं|नही|ना", "aata|ata|aati|ati|aaya|आता|आती|आया", "kya|क्या");
        C5609la0 a27 = a(enumC5359ka02, "kitni|कितनी", "baar|bar|बार", "bolu|bolun|bolu|bolunga|bolna|kahu|kahun|samjhau|samjhaun|samjhaau|bataun|batau|बोलूं|बोलू|बोलूँ|कहूं|कहूँ|समझाऊं|समझाऊँ|बताऊं");
        C5609la0 a28 = a(enumC5359ka02, "pagal|paagal|पागल", "ho|hai|h|hoti|he|हो|है|होती", "kya|क्या");
        C5609la0 a29 = a(enumC5359ka02, "pagal|paagal|पागल", "ho|हो", "gayi|gai|गई|गयी", "ho|हो");
        C5609la0 a30 = a(enumC5359ka02, "faltu|फालतू", "baat|baatein|baaten|बात|बातें");
        C5609la0 a31 = a(enumC5359ka02, "tameez|tamiz|तमीज़|तमीज", "se|से");
        C5609la0 a32 = a(enumC5359ka02, "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप", "bekar|bekaar|faltu|useless|worthless|stupid|idiot|dumb|bewakoof|bevkoof|bewkoof|gadhi|ullu|nalayak|kamchor|ghatiya|besharam|harami|chutiya|chutiye|बेकार|फालतू|बेवकूफ|गधी|उल्लू|नालायक|कामचोर|घटिया|बेशर्म|हरामी|स्टुपिड|इडियट|यूजलेस");
        C5609la0 a33 = a(enumC5359ka02, "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप", "bilkul|ekdum|ekdam|sach|bahut|badi|bade|बिल्कुल|एकदम|बहुत|बड़ी", "bekar|bekaar|faltu|useless|worthless|stupid|idiot|dumb|bewakoof|bevkoof|bewkoof|gadhi|ullu|nalayak|kamchor|ghatiya|besharam|harami|chutiya|chutiye|बेकार|फालतू|बेवकूफ|गधी|उल्लू|नालायक|कामचोर|घटिया|बेशर्म|हरामी|स्टुपिड|इडियट|यूजलेस");
        C5609la0 a34 = a(enumC5359ka02, "bekar|bekaar|faltu|useless|worthless|stupid|idiot|dumb|bewakoof|bevkoof|bewkoof|gadhi|ullu|nalayak|kamchor|ghatiya|besharam|harami|chutiya|chutiye|बेकार|फालतू|बेवकूफ|गधी|उल्लू|नालायक|कामचोर|घटिया|बेशर्म|हरामी|स्टुपिड|इडियट|यूजलेस", "ho|hai|h|hoti|he|हो|है|होती", "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप");
        C5609la0 a35 = a(enumC5359ka02, "you", "are|r|re", "stupid|useless|dumb|idiot|worthless");
        C5609la0 a36 = a(enumC5359ka02, "bhaad|bhad|भाड़|भाड", "me|mein|mai|में", "jao|ja|जाओ|जा");
        C5609la0 a37 = a(enumC5359ka02, "get", "lost");
        C5609la0 a38 = a(enumC5359ka02, "dafa|दफा", "ho|हो");
        C5609la0 a39 = a(enumC5359ka02, "aukat|aukaat|औकात");
        EnumC5359ka0 enumC5359ka03 = EnumC5359ka0.O;
        C5609la0 a40 = a(enumC5359ka03, "jaldi|जल्दी", "bolo|bol|batao|bata|बोलो|बोल|बताओ");
        C5609la0 a41 = a(enumC5359ka03, "baad|bad|बाद", "me|mein|mai|में", "baat|बात");
        C5609la0 a42 = a(enumC5359ka03, "abhi|अभी", "time|टाइम", "nahi|nhi|nahin|na|नहीं|नही|ना");
        C5609la0 a43 = a(enumC5359ka03, "time|टाइम", "nahi|nhi|nahin|na|नहीं|नही|ना", "hai|h|है");
        C5609la0 a44 = a(enumC5359ka03, "busy|बिजी", "hu|hoon|hun|हूं|हूँ|हू");
        C5609la0 a45 = a(enumC5359ka03, "pakao|pakau|पकाओ", "mat|मत");
        C5609la0 a46 = a(enumC5359ka03, "mat|मत", "pakao|पकाओ");
        EnumC5359ka0 enumC5359ka04 = EnumC5359ka0.P;
        C5609la0 a47 = a(enumC5359ka04, "moti|pagli|budhiya|chudail|nautanki|bandariya|chipkali|मोटी|पगली|बुढ़िया|चुड़ैल|नौटंकी");
        C5609la0 a48 = a(enumC5359ka04, "drama", "queen");
        EnumC5359ka0 enumC5359ka05 = EnumC5359ka0.Q;
        C5609la0 a49 = a(enumC5359ka05, "sorry|sory|sowwy|sorryy|सॉरी|सोरी");
        C5609la0 a50 = a(enumC5359ka05, "maaf|maf|maafi|mafi|माफ़|माफ|माफी|माफ़ी");
        C5609la0 a51 = a(enumC5359ka05, "galti|galati|गलती|ग़लती");
        C5609la0 a52 = a(enumC5359ka05, "apologize|apologise|forgive");
        EnumC5359ka0 enumC5359ka06 = EnumC5359ka0.R;
        C5609la0 a53 = a(enumC5359ka06, "jaan|jaanu|janu|baby|babu|shona|sona|darling|sweetheart|cutie|जान|जानू|बेबी|बाबू");
        C5609la0 a54 = a(enumC5359ka06, "maan|man|मान", "jao|ja|jaao|जाओ|जा");
        C5609la0 a55 = a(enumC5359ka06, "mana|manaa|मना", "raha|rha|रहा");
        EnumC5359ka0 enumC5359ka07 = EnumC5359ka0.S;
        C5609la0 a56 = a(enumC5359ka07, "bas|बस", "karo|kar|kro|bhi|करो|कर|भी");
        C5609la0 a57 = a(enumC5359ka07, "ladai|ladayi|jhagda|jhagada|लड़ाई|लडाई|झगड़ा|झगडा", "band|mat|khatam|nahi|बंद|मत|खत्म|नहीं");
        C5609la0 a58 = a(enumC5359ka07, "mat|मत", "lado|lad|लड़ो|लडो");
        C5609la0 a59 = a(enumC5359ka07, "lado|लड़ो|लडो", "mat|मत");
        EnumC5359ka0 enumC5359ka08 = EnumC5359ka0.T;
        C5609la0 a60 = a(enumC5359ka08, "love", "you|u|yu|यू");
        C5609la0 a61 = a(enumC5359ka08, "लव", "यू");
        C5609la0 a62 = a(enumC5359ka08, "pyaar|pyar|प्यार", "karta|करता", "hu|hoon|hun|हूं|हूँ|हू");
        C5609la0 a63 = a(enumC5359ka08, "meri|मेरी", "sab|सब", "kuch|kuchh|कुछ");
        C5609la0 a64 = a(enumC5359ka08, "tumhare|tere|तुम्हारे|तेरे", "bina|बिना");
        C5609la0 a65 = a(enumC5359ka08, "shaadi|shadi|शादी", "karogi|karegi|करोगी|करेगी");
        C5609la0 a66 = a(enumC5359ka08, "anniversary|सालगिरह|saalgirah|salgirah");
        C5609la0 a67 = a(enumC5359ka08, "hamesha|हमेशा", "saath|sath|साथ");
        EnumC5359ka0 enumC5359ka09 = EnumC5359ka0.V;
        a = TK.m(a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, a21, a22, a23, a24, a25, a26, a27, a28, a29, a30, a31, a32, a33, a34, a35, a36, a37, a38, a39, a40, a41, a42, a43, a44, a45, a46, a47, a48, a49, a50, a51, a52, a53, a54, a55, a56, a57, a58, a59, a60, a61, a62, a63, a64, a65, a66, a67, a(enumC5359ka09, "haha|hahaha|hahah|hehe|hihi|lol|lmao|rofl|हाहा|हेहे"), a(enumC5359ka09, "mazaak|mazak|majak|majaak|मज़ाक|मजाक"), a(enumC5359ka09, "kidding|jk"));
        b = TK.m("😂", "🤣", "😜", "😝", "😆", "😛", "😹");
    }

    public static C5609la0 a(EnumC5359ka0 enumC5359ka0, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            List d0 = AbstractC1564Pa2.d0(str, new char[]{'|'}, 0, 6);
            List list = MM1.a;
            ArrayList arrayList2 = new ArrayList(UK.t(d0, 10));
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                arrayList2.add(MM1.c((String) it.next()));
            }
            arrayList.add(SK.t0(arrayList2));
        }
        return new C5609la0(enumC5359ka0, arrayList);
    }
}
