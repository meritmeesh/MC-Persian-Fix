package merit.persian.fix;

import com.ibm.icu.text.ArabicShaping;

public class PersianShaper{
    public static String shape(String str){
        ArabicShaping ArabicShaper = new ArabicShaping(8);
        char original[] = str.toCharArray();
        char working[] = original.clone();
        for(int i = 0; i < working.length; ++i){
            switch(working[i]){
                case '\u067E':
                    working[i] = '\u0628';
                    break;
                
                case '\u0686':
                    working[i] = '\u062C';
                    break;

                case '\u0698':
                    working[i] = '\u0632';
                    break;
                
                case '\u06A9':
                    working[i] = '\u0643';
                    break;
                
                case '\u06AF':
                    working[i] = '\u0643';
                    break;
                
                case '\u06CC':
                    working[i] = '\u064A';
                    break;
                
            }
        }

        String arabized = new String(working);
        try {
            arabized = ArabicShaper.shape(arabized);
        } catch (Exception e) {
            return str;
        }

        char shaped[] = arabized.toCharArray();

        if(shaped.length == original.length){
            for(int i = 0; i < original.length; ++i){
                shaped[i] = converter(original[i], shaped[i]);
            }
            return new String(shaped);
        }
        else{
            return str;
        }
    }

    public static char converter(char persian, char arabic){
        char converted;
        switch (persian) {
            // پ
            case '\u067e':
                switch (arabic) {
                    case '\ufe8f':
                        converted = '\ufb56';
                        break;
                    case '\ufe90':
                        converted = '\ufb57';
                        break;
                    case '\ufe91':
                        converted = '\ufb58';
                        break;
                    case '\ufe92':
                        converted = '\ufb59';
                        break;
                    default:
                        converted = arabic;
                        break;
                }
                break;
            // ژ
            case '\u0698':
                switch (arabic) {
                    case '\ufe8a':
                        converted = '\ufb8a';
                        break;
                    case '\ufe8b':
                        converted = '\ufb8b';
                        break;
                    default:
                        converted = arabic;
                        break;
                }
                break;
            // ی
            case '\u06cc':
                switch (arabic) {
                    case '\ufef1':
                        converted = '\ufbfc';
                        break;
                    case '\ufef2':
                        converted = '\ufbfd';
                        break;
                    case '\ufef3':
                        converted = '\ufbfe';
                        break;
                    case '\ufef4':
                        converted = '\ufbff';
                        break;
                    default:
                        converted = arabic;
                        break;
                }
                break;
            // ک
            case '\u06a9':
                switch (arabic) {
                    case '\ufedd':
                        converted = '\ufb8e';
                        break;
                    case '\ufede':
                        converted = '\ufb8f';
                        break;
                    case '\ufedf':
                        converted = '\ufb90';
                        break;
                    case '\ufee0':
                        converted = '\ufb91';
                        break;
                    default:
                        converted = arabic;
                        break;
                }
                break;
            // گ
            case '\u06af':
                switch (arabic) {
                    case '\ufedd':
                        converted = '\ufb92';
                        break;
                    case '\ufede':
                        converted = '\ufb93';
                        break;
                    case '\ufedf':
                        converted = '\ufb94';
                        break;
                    case '\ufee0':
                        converted = '\ufb95';
                        break;
                    default:
                        converted = arabic;
                        break;
                }
                break;
            // چ
            case '\u0686':
                switch (arabic) {
                    case '\ufe9d':
                        converted = '\ufb7a';
                        break;
                    case '\ufe9e':
                        converted = '\ufb7b';
                        break;
                    case '\ufe9f':
                        converted = '\ufb7c';
                        break;
                    case '\ufea0':
                        converted = '\ufb7d';
                        break;
                    default:
                        converted = arabic;
                        break;

                }
                break;
            
            default:
                converted = arabic;
                break;
        }

        return converted;
    }
    
}