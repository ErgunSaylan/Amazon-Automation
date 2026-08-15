@Amazon
  Feature: Amazon Check Test Cases
    @BuyLowPricePencil
      Scenario: Buy Product
      Given user at home page
      When click sidebar
      Then click tümünü görüntüle
      When click Kırtasiye
      When click kalem
      When click kuruboya
      When click versatil kalemler
      When filter pentel
      When click filter
      Then click low to expensive
      When click first product
      When click sepete ekle
      When click cart Icon
      @BuyLowPricePencil1
      Scenario: Buy Product
        Given user at home page
        When reject cookies
        When click search bar
        Then write kalem
        Then click search icon
        When click versatil kalemler filter
        When click daha fazla görüntüle
        Then click pentel
        When click filter
        Then click low to expensive
        When click first product
        When click sepete ekle
        When click cart Icon
        @BuyAmazonBooks
        Scenario Outline: Buy Amazons Book
          Given user at home page
          When reject cookies
          When click search bar
          Then write "<data>"
          Then click search icon
          Then click edebiyat
          When filter klasikler
          When click tum sonuclar
          Then click for book details
          When click sepete ekle
          When click cart Icon
          Then click plus icon
          Then click minus icon
          When come back
          When click booktwo for details
          When click sepete ekle
          When click cart Icon
          When click garbage
          Examples:
            |data       |
            |kitap      |
        @BuyAmazonDynamic
        Scenario Outline: Buy Amazons Book
         Given user at home page
         When reject cookies
         When click search bar
         Then write "<data>"
         Then click search icon
         Then click edebiyat
         When filter klasikler
         When click tum sonuclar
         Then click  dyanmic sepete ekle
         When click cart Icon
         Examples:
             |data       |
             |kitap      |
        @BuyAmazonDynamicIndex
        Scenario Outline: Buy Amazons Book
          Given user at home page
          When reject cookies
          When click search bar
          Then write "<data>"
          Then click search icon
          Then click edebiyat
          When filter klasikler
          When click tum sonuclar
          Then click  dyanmic index sepete ekle
          When click cart Icon
          Examples:
            |data       |
            |kitap      |







