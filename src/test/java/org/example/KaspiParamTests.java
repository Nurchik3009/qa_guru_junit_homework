package org.example;

import com.codeborne.selenide.CollectionCondition;
import org.example.data.Language;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.List;
import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

@DisplayName("Параметризованные тесты для Kaspi Магазина")
public class KaspiParamTests {

    @BeforeEach
    void setUp() {
        open("https://kaspi.kz/shop/almaty/");
    }

    // 1. АННОТАЦИЯ @ValueSource
    @ValueSource(strings = {
            "ТЕЛЕФОНЫ И ГАДЖЕТЫ"
    })
    @ParameterizedTest(name = "При клике на категорию {0} должен отображаться верный заголовок")
    @Tag("BLOCKER")
    void checkMainCategoryNavigationTest(String categoryName) {
        $$(".navigation__link").find(text(categoryName)).click();

        $(".breadcrumbs__item_disabled").shouldBe(visible)
                .shouldHave(text("Телефоны и гаджеты в Алматы"));
    }

    // 2. АННОТАЦИЯ @CsvSource
    @CsvSource(value = {
            "Гаджеты, Гаджеты в Алматы",
            "Смартфоны, Смартфоны в Алматы"
    })
    @ParameterizedTest(name = "При клике на подкатегорию {0} должен отображаться заголовок {1}")
    @Tag("REGRESSION")
    void checkSubcategoryNavigationTest(String subcategoryName, String expectedTitle) {
        $$(".navigation__link").find(text("ТЕЛЕФОНЫ И ГАДЖЕТЫ")).click();
        $(".breadcrumbs__item_disabled").shouldBe(visible)
                .shouldHave(text("Телефоны и гаджеты в Алматы"));

        $$(".tree__link").find(text(subcategoryName)).click();
        $(".breadcrumbs__item_disabled").shouldBe(visible)
                .shouldHave(text(expectedTitle));
    }

    // 3. АННОТАЦИЯ @CsvFileSource
    @CsvFileSource(resources = "/test_data/CsvFileSourceTest.csv")
    @ParameterizedTest(name = "При клике на подкатегорию {0} должен отображаться заголовок {1}")
    @Tag("REGRESSION")
    void CsvFileSourceTest(String subcategoryName, String expectedTitle) {
        $$(".navigation__link").find(text("ТЕЛЕФОНЫ И ГАДЖЕТЫ")).click();
        $(".breadcrumbs__item_disabled").shouldBe(visible)
                .shouldHave(text("Телефоны и гаджеты в Алматы"));

        $$(".tree__link").find(text(subcategoryName)).click();
        $(".breadcrumbs__item_disabled").shouldBe(visible)
                .shouldHave(text(expectedTitle));
    }

    // 4. АННОТАЦИЯ @MethodSource

    static Stream<Arguments> kaspiSiteShouldDisplayCorrectTextDependingOnLanguage() {
        return Stream.of(
                Arguments.of(
                        Language.KZ,
                        "Қаз",
                        Language.KZ.description
                ),
                Arguments.of(
                        Language.RU,
                        "Рус",
                        Language.RU.description
                )
        );
    }

    @MethodSource("kaspiSiteShouldDisplayCorrectTextDependingOnLanguage")
    @ParameterizedTest(name = "Для языка {0} нажимаем на {1} и проверяем текст {2}")
    @Tag("SMOKE")
    void kaspiSiteShouldDisplayCorrectTextDependingOnLanguage(Language language, String langButtonText, String expectedText) {

        open("https://kaspi.kz/");

        $$(".lang-switcher__item").find(text(langButtonText)).click();

        $(".services__main-title").shouldBe(visible).shouldHave(text(expectedText));
    }
}