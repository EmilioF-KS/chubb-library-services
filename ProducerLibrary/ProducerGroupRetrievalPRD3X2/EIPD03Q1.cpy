      ******************************************************************
      * COPYBOOK EIPD03Q1
      * SIZE -   11004
      *
      * CREATED:        11/29/10
      * SERVICE:        PRD3X2 ICC PRODUCER GROUP RETRIEVAL
      * OPERATION:      GetProducerGroupWithMembershipList3X2
      ******************************************************************
       01 PD03Q1-MSG-REQUEST.
        02 PD03Q1-GET-PROD-GRP-MEMBR-LIST.
           05 PD03Q1-HEADER.
              10 PD03Q1-OPERATION-NAME              PIC X(48).
              10 PD03Q1-USERID-CODE                 PIC X(08).
              10 PD03Q1-SRC-SYS-CODE                PIC X(02).
              10 PD03Q1-HEADER-FILLER               PIC X(150).
           05 PD03Q1-REQUEST-DATA.
              10 PD03Q1-PROD-GRP-MEMBR-LIST OCCURS 25 TIMES
                 INDEXED BY X-PD03Q1-PROD-GRP-MEMBR-LIST.
                 15 PD03Q1-PROD-GRP-SET.
                    20 PD03Q1-PROD-GRP-NAME         PIC X(35).
                    20 PD03Q1-ORGANIZ-TYP-ABBR      PIC X(10).
                    20 PD03Q1-ORGANIZ-CODE          PIC X(10).
                 15 PD03Q1-PROD-GRP-ID              PIC X(18).
                 15 PD03Q1-PROD-GRP-TAG-DESC        PIC X(254).
                 15 PD03Q1-PROD-GRP-LIST-FILLER     PIC X(100).
              10 PD03Q1-PROD-GRP-MEMBER-EFF-DT      PIC X(10).
              10 PD03Q1-PROD-GRP-MEMBER-EXP-DT      PIC X(10).
              10 PD03Q1-PROD-CURRENT-DATA-IND       PIC X(01).
              10 PD03Q1-PROD-FILLER                 PIC X(100).
