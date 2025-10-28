      ******************************************************************
      * COPYBOOK EIPR02Q1
      * SIZE -   1591
      *
      * CREATED:        05/13/10
      * SERVICE:        PRD2X1 ICC PRODUCER RETRIEVAL
      * OPERATION:      GetProducerWithCommisionRates
      ******************************************************************
       01 PD02Q1-MSG-REQUEST.
        02 PD02Q1-GET-PRODUCER.
           05 PD02Q1-HEADER.
              10 PD02Q1-OPERATION-NAME              PIC X(48).
              10 PD02Q1-HEADER-FILLER               PIC X(160).
           05 PD02Q1-REQUEST-DATA.
              10 PD02Q1-GET-PROD-COMM-RT-INPUTS OCCURS 10 TIMES
                 INDEXED BY X-PD02Q1-COMM-RT.
                 15 PD02Q1-LOB-NAME                 PIC X(40).
                 15 PD02Q1-LOB-TYP-CODE             PIC X(01).
                 15 PD02Q1-ENTRPRS-OWNRSHIP-CODE    PIC X(01).
                 15 PD02Q1-POL-TYP-CODE             PIC X(02).
                 15 PD02Q1-POL-TYP-SUB-CODE         PIC X(02).
                 15 PD02Q1-MRKTG-PGM-CODE           PIC X(03).
                 15 PD02Q1-INPUTS-FILLER            PIC X(50).
              10 PD02Q1-PROD-NO                     PIC X(07).
              10 PD02Q1-PROD-SUB-NO                 PIC X(05).
              10 PD02Q1-ADDL-OPTIONS-TXT OCCURS 10 TIMES
                 INDEXED BY X-PD02Q1-ADDL-OPTIONS-TXT.
                 15 PD02Q1-ADDL-OPTION-TXT          PIC X(25).
              10 PD02Q1-AS-OF-DATE                  PIC X(10).
              10 PD02Q1-SRC-SYS-TRANS-TYP-NAME      PIC X(15).
              10 PD02Q1-BOOKING-ENTRY-TYP-CODE      PIC X(03).
              10 PD02Q1-INSR-NO                     PIC X(03).
              10 PD02Q1-REQUEST-FILLER              PIC X(100).
