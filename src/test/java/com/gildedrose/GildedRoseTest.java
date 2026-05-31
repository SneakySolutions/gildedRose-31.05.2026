package com.gildedrose;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @ParameterizedTest
    @CsvSource(value = {
        // Normal item
        "Normal Item| 10 | 20 | 9  | 19",
        "Normal Item| 1  | 20 | 0  | 19",
        "Normal Item| 0  | 20 | -1 | 18",
        "Normal Item| 0  | 1  | -1 | 0",

        // Aged Brie
        "Aged Briee| 10 | 20 | 9  | 19",
        "Aged Briee| 1  | 20 | 0 | 19",
        "Aged Briee| 0  | 20 | -1 | 18",
        "Aged Briee| 0  | 1 | -1 | 0",

        // Aged Brie
        "Aged Brie| 10 | 20 | 9  | 21",
        "Aged Brie| 0  | 20 | -1 | 22",
        "Aged Brie| 0  | 49 | -1 | 50",
        "Aged Brie| 0  | 50 | -1 | 50",

        // Backstage passes
        "Backstage passes to a TAFKAL80ETC concert| 12 | 20 | 11 | 21",
        "Backstage passes to a TAFKAL80ETC concert| 11 | 20 | 10 | 22",
        "Backstage passes to a TAFKAL80ETC concert| 6  | 20 | 5  | 23",
        "Backstage passes to a TAFKAL80ETC concert| 1  | 20 | 0  | 23",
        "Backstage passes to a TAFKAL80ETC concert| 0  | 20 | -1 | 0",
        "Backstage passes to a TAFKAL80ETC concert| 6  | 49 | 5  | 50",

        // Sulfuras
        "Sulfuras, Hand of Ragnaros| 10 | 80 | 10 | 80",
        "Sulfuras, Hand of Ragnaros| 0  | 80 | 0  | 80",
        "Sulfuras, Hand of Ragnaros| -1 | 80 | -1 | 80",

        // Conjured
        "Conjured Mana Cake| 10 | 20 | 9  | 18",
        "Conjured Mana Cake| 0  | 20 | -1 | 16",
        "Conjured Mana Cake| 0  | 3  | -1 | 0"
    }, delimiter = '|')
    void when_updateQuality__thenItsValuesChangeCorrectly(String itemName,
                                                                       int initialSellIn,
                                                                       int initialQuality,
                                                                       int expectedSellIn,
                                                                       int expectedQuality) {
        // GIVEN
        Item[] items = new Item[] { new Item(itemName, initialSellIn, initialQuality) };

        GildedRose app = new GildedRose(items);

        // WHEN
        app.updateQuality();

        // THEN
        assertEquals(expectedQuality, items[0].quality);
        assertEquals(expectedSellIn, items[0].sellIn);
    }
}
