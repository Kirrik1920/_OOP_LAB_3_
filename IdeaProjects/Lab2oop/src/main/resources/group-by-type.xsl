<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="xml" indent="yes"/>

    <xsl:key name="by-type" match="Deposit" use="@type"/>

    <xsl:template match="/Bank">
        <GroupedBank name="{@name}" country="{@country}">
            <xsl:apply-templates select="Deposit[generate-id() = generate-id(key('by-type', @type)[1])]"/>
        </GroupedBank>
    </xsl:template>

    <xsl:template match="Deposit">
        <xsl:variable name="currentType" select="@type"/>
        <xsl:element name="{translate($currentType, 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ')}">
            <xsl:copy-of select="key('by-type', $currentType)"/>
        </xsl:element>
    </xsl:template>

</xsl:stylesheet>

