      ******************************************************************
      * COPYBOOK EICP12P1
      * SIZE -   4783
      *
      * CREATED:        01/03/17
      * SERVICE:        CRP12X2    MQ Cobol Currency Exchange Rate
      *                            Retrieval Service
      * OPERATION:      GetCurrencyExchangeRate12X2
      ******************************************************************
       01 CP12P1-MSG-REPLY.
        02 CP12P1-CURNCY-EXCHG-RATE-REPLY.
           05 CP12P1-REPLY-STATUS.
              10 CP12P1-STATUS-CODE                         PIC X(01).
              10 CP12P1-ERR-MSG-CNT                         PIC 9(04).
              10 CP12P1-ERR-DATA OCCURS 10 TIMES
                                 INDEXED BY X-CP12P1-ERR-DATA.
                 15 CP12P1-ERR-CODE                         PIC X(10).
                 15 CP12P1-ERR-SVRTY-LVL-CODE               PIC X(01).
                 15 CP12P1-ERR-DESC                         PIC X(255).
                 15 CP12P1-ERR-FILLER1                      PIC X(75).
                 15 CP12P1-ERR-SRC-ID                       PIC X(50).
                 15 CP12P1-ERR-FILLER2                      PIC X(75).
           05 CP12P1-REPLY-DATA.
              10 CP12P1-CURNCY-EXCHG-RATE           PIC S99V9(6).
              10 CP12P1-EXCHG-RATE-DATE             PIC X(10).
              10 CP12P1-FILLER                      PIC X(100).
