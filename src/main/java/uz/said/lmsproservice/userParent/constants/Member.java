package uz.said.lmsproservice.userParent.constants;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum Member {
    FATHER(
            "Ota",
                    "Отец",
                    "Ота",
                    "Father"
    ),
    MOTHER(
            "Ona",
                    "Мать",
                    "Она",
                    "Mother"
    ),
    SISTER(
            "Opa-singil",
                    "Сестра",
                    "Опа-сингил",
                    "Sister"
    ),
    BROTHER(
            "Aka-uka",
                    "Брат",
                    "Ака-ука",
                    "Brother"
    ),
    HUSBAND(
            "Er",
                    "Муж",
                    "Эр",
                    "Husband"
    ),
    WIFE(
            "Xotin",
                    "Жена",
                    "Хотин",
                    "Wife"
    ),
    SON(
            "O‘g‘il",
                    "Сын",
                    "Ўғил",
                    "Son"
    ),
    DAUGHTER(
            "Qiz",
                    "Дочь",
                    "Қиз",
                    "Daughter"
    ),
    OTHER(
            "Boshqa",
                    "Башка",
                    "Бошқа",
                    "Other"
    );

    private String nameUz;
    private String nameRu;
    private String nameCyr;
    private String nameEn;

    @JsonProperty("code")
    public String getCode() {
        return this.name();
    }

    Member(String nameUz,
                 String nameRu,
                 String nameCyr,
                 String nameEn) {
        this.nameUz = nameUz;
        this.nameRu = nameRu;
        this.nameCyr = nameCyr;
        this.nameEn = nameEn;
    }
}
