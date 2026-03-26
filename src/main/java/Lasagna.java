public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int _Already_Minutes_In_oven){
        int _Return_thisTime = expectedMinutesInOven() - _Already_Minutes_In_oven;
        return _Return_thisTime;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int _Layer_Added_By_Chef){
        return _Layer_Added_By_Chef * 2;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int _Layer_Added_By_Chef, int _Time_It_Is_In_THE_OVen){
        int _To_Reutnr_Valeu;
        int _Work_Time_For_Adding_The_Layer = _Layer_Added_By_Chef * 2;
        int _Remining_Time = remainingMinutesInOven(_Time_It_Is_In_THE_OVen);
        _To_Reutnr_Valeu = _Work_Time_For_Adding_The_Layer + _Time_It_Is_In_THE_OVen;
        return _To_Reutnr_Valeu;
    }
}
