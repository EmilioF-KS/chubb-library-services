      ******************************************************************
      * COPYBOOK EIPD05P1
      * SIZE -   11773 - 31273
      *
      * CREATED:        05/15/13
      * SERVICE:        PRD5X2 ICC PRODUCER SPECIAL
      *                            ARRANGEMENT RETRIEVAL
      * OPERATION:      GetProducerSpecialArrangement5X2
      ******************************************************************
       01 PD05P1-MSG-REPLY.
        02 PD05P1-GET-PRODUCER-SP-ARRNG.
           05 PD05P1-REPLY-STATUS.
              10 PD05P1-STATUS-CODE                       PIC X(01).
              10 PD05P1-ERR-MSG-CNT                       PIC 9(04).
              10 PD05P1-ERR-DATA OCCURS 25 TIMES
                 INDEXED BY X-PD05P1-ERR-DATA.
                 15 PD05P1-ERR-CODE                       PIC X(10).
                 15 PD05P1-ERR-SVRTY-LVL-CODE             PIC X(01).
                 15 PD05P1-ERR-DESC                       PIC X(255).
                 15 PD05P1-ERR-FILLER1                    PIC X(75).
                 15 PD05P1-ERR-SRC-ID                     PIC X(50).
                 15 PD05P1-ERR-FILLER2                    PIC X(75).
           05 PD05P1-REPLY-DATA.
              10 PD05P1-SP-ARRNG-PROD-NO                  PIC X(07).
              10 PD05P1-SP-ARRNG-PROD-SUB-NO              PIC X(05).
              10 PD05P1-SP-ARRNG-ORIG-CURNCY-CD           PIC X(03).
              10 PD05P1-SP-ARRNG-FEE-CNT                  PIC 9(03).
              10 PD05P1-SP-ARRNG-FILLER                   PIC X(100).
              10 PD05P1-SP-ARRNG-FEE OCCURS 0 TO 100
                 DEPENDING ON PD05P1-SP-ARRNG-FEE-CNT
                 INDEXED BY X-PD05P1-SP-ARRNG-FEE.
                 15 PD05P1-SP-ARRNG-FEE-SEG-TYP-DE        PIC X(30).
                 15 PD05P1-SP-ARRNG-FEE-BASIS-DESC        PIC X(30).
                 15 PD05P1-SP-ARRNG-FEE-TYP-DESC          PIC X(30).
                 15 PD05P1-SP-ARRNG-FEE-VALUE             PIC S9(13)V99.
                 15 PD05P1-SP-ARRNG-MIN-FEE-PCT           PIC S9(3)V99.
                 15 PD05P1-SP-ARRNG-MAX-FEE-PCT           PIC S9(3)V99.
                 15 PD05P1-SP-ARRNG-MIN-FEE-AMT           PIC S9(13)V99.
                 15 PD05P1-SP-ARRNG-MAX-FEE-AMT           PIC S9(13)V99.
                 15 PD05P1-SP-ARRNG-FEE-FILLER            PIC X(50).
