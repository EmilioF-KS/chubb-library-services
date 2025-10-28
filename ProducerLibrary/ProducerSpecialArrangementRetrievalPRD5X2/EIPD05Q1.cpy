      ******************************************************************
      * COPYBOOK EIPD05Q1
      * SIZE -   389
      *
      * CREATED:        05/15/13
      * SERVICE:        PRD5X2 ICC PRODUCER SPECIAL
      *                            ARRANGEMENT RETRIEVAL
      * OPERATION:      GetProducerSpecialArrangement5X2
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 PD05Q1-MSG-REQUEST.
        02 PD05Q1-GET-PRODUCER-SP-ARRNG.
           05 PD05Q1-HEADER.
              10 PD05Q1-OPERATION-NAME              PIC X(48).
              10 PD05Q1-USER-ID                     PIC X(08).
              10 PD05Q1-SRC-SYS-CODE                PIC X(02).
              10 PD05Q1-FILLER1                     PIC X(150).
           05 PD05Q1-REQUEST-DATA.
              10 PD05Q1-PROD-NO                     PIC X(07).
              10 PD05Q1-PROD-SUB-NO                 PIC X(05).
              10 PD05Q1-RISK-CNTRY-CODE             PIC X(03).
              10 PD05Q1-RISK-ST-PROV-ABBR           PIC X(04).
              10 PD05Q1-RISK-PSTL-ST-ABBR           PIC X(02).
              10 PD05Q1-SP-ARRNG-TY-CODE            PIC X(03).
              10 PD05Q1-TRANS-EFF-DATE              PIC X(10).
              10 PD05Q1-LOB-TYP-CODE                PIC X(01).
              10 PD05Q1-LOB-NAME                    PIC X(40).
              10 PD05Q1-POL-TYP-CODE                PIC X(02).
              10 PD05Q1-POL-TYP-SUB-CODE            PIC X(02).
              10 PD05Q1-INSR-NO                     PIC X(02).
              10 PD05Q1-REQUEST-FILLER              PIC X(100).
