      ******************************************************************
      * COPYBOOK EICP12Q1
      * SIZE 574
      *
      * CREATED:        01/03/17
      * SERVICE:        CRP12X2    MQ Cobol Currency Exchange Rate
      *                            Retrieval Service
      * OPERATION:      GetCurrencyExchangeRate12X2
      ******************************************************************
       01 CP12Q1-MSG-REQUEST.
        02 CP12Q1-CURNCY-EXCHG-RATE-RQST.
           05 CP12Q1-HEADER.
              10 CP12Q1-OPERATION-NAME              PIC X(48).
              10 CP12Q1-USER-ID                     PIC X(08).
              10 CP12Q1-SRC-SYS-CODE                PIC X(02).
              10 CP12Q1-FILLER1                     PIC X(150).
           05 CP12Q1-REQUEST-DATA.
              10 CP12Q1-AS-OF-DATE                  PIC X(10).
              10 CP12Q1-FROM-ISO-CURNCY-CODE        PIC X(03).
              10 CP12Q1-TO-ISO-CURNCY-CODE          PIC X(03).
              10 CP12Q1-ADDL-OPTIONS-TXT OCCURS 10 TIMES
                    INDEXED BY X-CP12Q1-ADDL-OPTIONS-TXT.
                 15 PD06Q1-ADDL-OPTION-TXT          PIC X(25).
              10 CP12Q1-FILLER                      PIC X(100).
