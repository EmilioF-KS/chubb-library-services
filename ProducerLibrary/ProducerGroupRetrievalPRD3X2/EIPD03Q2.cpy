      ******************************************************************
      * COPYBOOK EIPD03Q2
      * SIZE -   31948
      *
      * CREATED:        11/29/10
      * SERVICE:        PRD3X2 ICC PRODUCER GROUP RETRIEVAL
      * OPERATION:      GetProducerIdentifierWithGroupList3X2
      ******************************************************************
       01 PD03Q2-MSG-REQUEST.
        02 PD03Q2-GET-PROD-ID-GRP-LIST.
           05 PD03Q2-HEADER.
              10 PD03Q2-OPERATION-NAME              PIC X(48).
              10 PD03Q2-USERID-CODE                 PIC X(08).
              10 PD03Q2-SRC-SYS-CODE                PIC X(02).
              10 PD03Q2-HEADER-FILLER               PIC X(150).
           05 PD03Q2-REQUEST-DATA.
              10 PD03Q2-PROD-ID-GRP-LIST OCCURS 100 TIMES
              INDEXED BY X-PD03Q2-PROD-ID-GRP-LIST.
                 15 PD03Q2-PROD-NO                  PIC X(07).
                 15 PD03Q2-PROD-SUB-NO              PIC X(05).
                 15 PD03Q2-PROD-TAG-DESC            PIC X(254).
                 15 PD03Q2-PROD-FILLER              PIC X(50).
              10 PD03Q2-ORGANIZ-TYP-ABBR            PIC X(10).
              10 PD03Q2-ORGANIZ-CODE                PIC X(10).
              10 PD03Q2-PROD-GRP-MEMBER-EFF-DT      PIC X(10).
              10 PD03Q2-PROD-GRP-MEMBER-EXP-DT      PIC X(10).
              10 PD03Q2-PROD-FILLER                 PIC X(100).
